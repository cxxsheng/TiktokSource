package com.bytedance.news.common.settings.api.annotation;

/* loaded from: classes.dex */
public interface ITypeConverter<T> {
    String from(T t2);

    T to(String str);
}
