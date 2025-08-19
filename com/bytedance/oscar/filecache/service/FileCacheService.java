package com.bytedance.oscar.filecache.service;

import X.AbstractC372720Ecd;
import X.InterfaceC372740Ecf;
import X.InterfaceC857810XeC;
import android.content.Context;
import com.bytedance.oscar.filecache.path.PathProviders;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class FileCacheService {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static Context LIZJ;
    public static CoroutineDispatcher LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static final FileCacheService LJI;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FileCacheService.class), "cache", "getCache()Ljava/util/concurrent/ConcurrentHashMap;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LJI = new FileCacheService();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(111));
    }

    public static InterfaceC857810XeC LIZ(FileCacheService fileCacheService, String str, AbstractC372720Ecd abstractC372720Ecd) {
        Object objPutIfAbsent;
        PathProviders.LIZJ.getClass();
        Lazy lazy = PathProviders.LIZIZ;
        KProperty[] kPropertyArr = PathProviders.LIZ;
        InterfaceC372740Ecf interfaceC372740Ecf = (InterfaceC372740Ecf) lazy.getValue();
        fileCacheService.getClass();
        if (LJ) {
            Lazy lazy2 = LIZIZ;
            KProperty[] kPropertyArr2 = LIZ;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) lazy2.getValue();
            Object cacheDir = concurrentHashMap.get(str);
            if (cacheDir == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (cacheDir = new CacheDir(str, true, interfaceC372740Ecf, abstractC372720Ecd)))) != null) {
                cacheDir = objPutIfAbsent;
            }
            CacheDir cacheDir2 = (CacheDir) cacheDir;
            GlobalScope globalScope = GlobalScope.INSTANCE;
            LJI.getClass();
            CoroutineDispatcher coroutineDispatcher = LIZLLL;
            if (coroutineDispatcher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
            }
            BuildersKt__Builders_commonKt.launch$default(globalScope, coroutineDispatcher, null, new CacheDir$onFetch$1(cacheDir2, null), 2, null);
            return (InterfaceC857810XeC) cacheDir;
        }
        throw new RuntimeException("Please init FileCacheService first!");
    }
}
