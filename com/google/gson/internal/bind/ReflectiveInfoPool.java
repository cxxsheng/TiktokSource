package com.google.gson.internal.bind;

import com.google.gson.internal.bind.IReflectiveInfoPool;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class ReflectiveInfoPool implements IReflectiveInfoPool {
    public static ReflectiveInfoPool sInstance;
    public final Map<TypeToken<?>, List<ReflectiveInfo>> mReflectCache = new WeakHashMap();
    public final Map<Class<?>, Field[]> mFieldsMap = new ConcurrentHashMap();
    public final Map<TypeToken<?>, Map<Field, ReflectiveInfo>> mReflectMap = new ConcurrentHashMap();
    public final Map<TypeToken<?>, TypeToken<?>> mSuperTypeMap = new WeakHashMap();
    public final Map<TypeToken<?>, Counter> mTheatrePorter = new HashMap();

    public static class Counter {
        public int count;

        public Counter() {
        }
    }

    public static IReflectiveInfoPool get() {
        ReflectiveInfoPool reflectiveInfoPool = sInstance;
        if (reflectiveInfoPool != null) {
            return reflectiveInfoPool;
        }
        synchronized (ReflectiveInfoPool.class) {
            if (sInstance == null) {
                sInstance = new ReflectiveInfoPool();
            }
        }
        return sInstance;
    }

    @Override // com.google.gson.internal.bind.IReflectiveInfoPool
    public Field[] findFieldsByType(Class<?> cls) {
        return this.mFieldsMap.get(cls);
    }

    @Override // com.google.gson.internal.bind.IReflectiveInfoPool
    public List<ReflectiveInfo> findReflectiveIfsByType(TypeToken<?> typeToken) {
        List<ReflectiveInfo> list;
        synchronized (this.mReflectCache) {
            list = this.mReflectCache.get(typeToken);
        }
        return list;
    }

    @Override // com.google.gson.internal.bind.IReflectiveInfoPool
    public TypeToken<?> findSuperType(TypeToken<?> typeToken) {
        TypeToken<?> typeToken2;
        synchronized (this.mSuperTypeMap) {
            typeToken2 = this.mSuperTypeMap.get(typeToken);
        }
        return typeToken2;
    }

    @Override // com.google.gson.internal.bind.IReflectiveInfoPool
    public void appearance(TypeToken<?> typeToken) {
        synchronized (this.mTheatrePorter) {
            Counter counter = this.mTheatrePorter.get(typeToken);
            if (counter != null) {
                int i = counter.count - 1;
                counter.count = i;
                if (i == 0) {
                    this.mTheatrePorter.remove(typeToken);
                    this.mFieldsMap.remove(typeToken.getRawType());
                    this.mReflectMap.remove(typeToken);
                }
            } else {
                throw new RuntimeException("abnormal appearances");
            }
        }
    }

    @Override // com.google.gson.internal.bind.IReflectiveInfoPool
    public void entrance(TypeToken<?> typeToken) {
        synchronized (this.mTheatrePorter) {
            Counter counter = this.mTheatrePorter.get(typeToken);
            if (counter == null) {
                counter = new Counter();
                this.mTheatrePorter.put(typeToken, counter);
            }
            counter.count++;
        }
    }

    @Override // com.google.gson.internal.bind.IReflectiveInfoPool
    public void saveFields(Class<?> cls, Field[] fieldArr) {
        this.mFieldsMap.put(cls, fieldArr);
    }

    @Override // com.google.gson.internal.bind.IReflectiveInfoPool
    public void saveReflectiveIfs(TypeToken<?> typeToken, List<ReflectiveInfo> list) {
        synchronized (this.mReflectCache) {
            this.mReflectCache.put(typeToken, list);
        }
    }

    @Override // com.google.gson.internal.bind.IReflectiveInfoPool
    public void saveSuperType(TypeToken<?> typeToken, TypeToken<?> typeToken2) {
        synchronized (this.mSuperTypeMap) {
            this.mSuperTypeMap.put(typeToken, typeToken2);
        }
    }

    @Override // com.google.gson.internal.bind.IReflectiveInfoPool
    public IReflectiveInfoPool.CreateResult obtainOrCreate(TypeToken<?> typeToken, Field field) {
        Map<Field, ReflectiveInfo> concurrentHashMap = this.mReflectMap.get(typeToken);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            synchronized (this.mReflectMap) {
                Map<Field, ReflectiveInfo> map = this.mReflectMap.get(typeToken);
                if (map == null) {
                    this.mReflectMap.put(typeToken, concurrentHashMap);
                } else {
                    concurrentHashMap = map;
                }
            }
        }
        ReflectiveInfo reflectiveInfo = concurrentHashMap.get(field);
        boolean z = false;
        if (reflectiveInfo == null) {
            reflectiveInfo = new ReflectiveInfo();
            synchronized (concurrentHashMap) {
                ReflectiveInfo reflectiveInfo2 = concurrentHashMap.get(field);
                if (reflectiveInfo2 == null) {
                    concurrentHashMap.put(field, reflectiveInfo);
                    z = true;
                } else {
                    reflectiveInfo = reflectiveInfo2;
                }
            }
        }
        return new IReflectiveInfoPool.CreateResult(reflectiveInfo, z);
    }
}
