package com.bytedance.android.livesdkapi.service;

import X.C04MQ;
import X.C1120604Jt;
import X.C2273031DrG;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

@ServiceLookup("com.bytedance.android.livesdk.summer.AcceleratedService")
/* loaded from: classes46.dex */
public interface IAcceleratedService extends IService {
    int attachTask(int i, C1120604Jt c1120604Jt, Context context, int i2, String str);

    <R> int attachTask(int i, C1120604Jt c1120604Jt, String str, Function0<? extends R> function0);

    <R> int attachTask(int i, C1120604Jt c1120604Jt, String str, Function0<? extends R> function0, Function1<? super R, Unit> function1);

    <R> int attachTask(C1120604Jt c1120604Jt, String str, Function0<? extends R> function0);

    <R> int attachToHost(int i, int i2, int i3, int i4, Function0<? extends R> function0);

    <R> int attachToHost(int i, int i2, int i3, Function0<? extends R> function0);

    int attachToRoom(int i, Context context, int i2, String str);

    <R> int attachToRoom(int i, String str, Function0<? extends R> function0);

    <R> int attachToRoom(int i, String str, Function0<? extends R> function0, Function1<? super R, Unit> function1);

    <R> int attachToRoom(String str, Function0<? extends R> function0);

    C2273031DrG getGlobalLiveLifecycle(int i);

    int getLiveTheme();

    <T extends View> View lookup(int i, Class<T> cls, Context context, ViewGroup viewGroup, int i2);

    <T> T lookup(int i, Class<T> cls);

    <T> T lookup(int i, Class<T> cls, Function0<? extends T> function0);

    <T> T lookup(Class<T> cls);

    <T> T lookup(Class<T> cls, Function0<? extends T> function0);

    void onEnter(C04MQ c04mq);

    void onExit(C04MQ c04mq);

    void onInLive(C04MQ c04mq);

    void onLaunch(C04MQ c04mq);

    void onPreload(C04MQ c04mq);

    void onShutdown(C04MQ c04mq);

    void release(int i);

    void setLiveTheme(int i);
}
