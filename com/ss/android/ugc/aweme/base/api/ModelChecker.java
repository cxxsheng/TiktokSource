package com.ss.android.ugc.aweme.base.api;

import O.O;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.base.api.exceptions.local.JSONParseException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* loaded from: classes21.dex */
public abstract class ModelChecker implements Parcelable {
    public static final Parcelable.Creator<ModelChecker> CREATOR = new C445510HSg(ModelChecker.class);
    public static final Object LOCK = new Object();
    public static final Map<Class<?>, List<Field>> REQUIRED_MAP = Collections.synchronizedMap(new RenamedArrayMap());

    public ModelChecker(Parcel parcel) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public ModelChecker() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T checkValid() {
        Class<?> cls = getClass();
        initRequiredFieldMap(cls);
        List<Field> list = REQUIRED_MAP.get(cls);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                Field field = list.get(i);
                if (field.get(this) == null) {
                    new StringBuilder();
                    throw new JsonSyntaxException(O.C("Unexpected null value in ", cls.getName(), ", required field: ", field.getName()));
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.api.mod27", "chval", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new AssertionError();
            }
        }
        return this;
    }

    public static RuntimeException getCompatibleException(ExecutionException executionException) throws Throwable {
        Throwable cause = executionException.getCause();
        if (cause instanceof ApiServerException) {
            return (RuntimeException) cause;
        }
        if (cause instanceof JsonParseException) {
            return new JSONParseException(cause);
        }
        throw cause;
    }

    public static void initRequiredFieldMap(Class<?> cls) {
        if (REQUIRED_MAP.get(cls) == null) {
            synchronized (LOCK) {
                Field[] declaredFields = cls.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.getAnnotation(Required.class) != null) {
                        field.setAccessible(true);
                        arrayList.add(field);
                    }
                }
                REQUIRED_MAP.put(cls, Collections.unmodifiableList(arrayList));
            }
        }
    }
}
