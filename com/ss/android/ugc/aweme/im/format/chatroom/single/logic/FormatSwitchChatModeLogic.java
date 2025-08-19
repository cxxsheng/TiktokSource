package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C1707790uQw;
import X.C1707900uR7;
import X.C1711350uWg;
import X.C1745020vOz;
import X.C1751770vZs;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1728110uxi;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.AvatarRoomRole;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.SwitchSource;
import com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS19S0410000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class FormatSwitchChatModeLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final MutableLiveData<FormatChatMode> c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final CompositeDisposable f;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        this.f.clear();
        EventBusWrapper.unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatSwitchChatModeLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatSwitchChatModeLogic.class, "formatLogger", "getFormatLogger()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Subscribe
    public final void onEvent(C1707900uR7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIILLIIL(event.LIZ, SwitchSource.MODE_DIFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSwitchChatModeLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = new MutableLiveData<>();
        this.d = getInjectionAware().LJI(this, FormatPlayServiceLogic.class, null);
        this.e = getInjectionAware().LJI(this, FormatLoggerServiceLogic.class, null);
        this.f = new CompositeDisposable();
    }

    public final void LJIILLIIL(FormatChatMode toMode, SwitchSource switchSource) {
        boolean z;
        C1711350uWg c1711350uWg;
        boolean z2;
        long formatId;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value;
        String bizRoomId;
        Long longOrNull;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        FormatRoom value2;
        FormatRoom.FormatUser formatInfo;
        InterfaceC1162204Zt<FormatChatMode> interfaceC1162204ZtEl1;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl13;
        FormatRoom value3;
        FormatRoom value4;
        String disableSwitchAvatarModeReason;
        Intrinsics.checkNotNullParameter(toMode, "toMode");
        Intrinsics.checkNotNullParameter(switchSource, "switchSource");
        FormatChatMode formatChatMode = FormatChatMode.TEXT;
        if (toMode == formatChatMode) {
            z = true;
        } else {
            z = false;
        }
        ReadOnlyProperty readOnlyProperty = this.d;
        KProperty<?>[] kPropertyArr = g;
        FormatPlayServiceLogic formatPlayServiceLogic = (FormatPlayServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[0]);
        C1711350uWg c1711350uWg2 = null;
        if (formatPlayServiceLogic != null) {
            c1711350uWg = formatPlayServiceLogic.e;
            if (c1711350uWg != null && (interfaceC1162704ZyKl13 = c1711350uWg.kl1()) != null && (value3 = interfaceC1162704ZyKl13.getValue()) != null && value3.getDisableSwitchAvatarMode()) {
                C1707790uQw c1707790uQw = C1707790uQw.LIZIZ;
                c1707790uQw.LIZ("disableSwitchAvatarMode is true");
                if (switchSource == SwitchSource.USER_CLICK && (value4 = c1711350uWg.kl1().getValue()) != null && (disableSwitchAvatarModeReason = value4.getDisableSwitchAvatarModeReason()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("disableSwitchAvatarModeReason is ");
                    sb.append(disableSwitchAvatarModeReason);
                    c1707790uQw.LIZ(StringBuilderCache.release(sb));
                    if (StringExtKt.isNotNullOrEmpty(disableSwitchAvatarModeReason)) {
                        C1745020vOz.LJIIIIZZ((Context) getInjectionAware().get(Context.class, null), disableSwitchAvatarModeReason, 0, 12);
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            c1711350uWg = null;
        }
        if (z) {
            if (c1711350uWg != null && (interfaceC1162204ZtEl1 = c1711350uWg.el1()) != null) {
                interfaceC1162204ZtEl1.setValue(toMode);
            }
            HashMap map = new HashMap();
            map.put("to_status", "close");
            FormatLoggerServiceLogic formatLoggerServiceLogic = (FormatLoggerServiceLogic) this.e.getValue(this, kPropertyArr[1]);
            if (formatLoggerServiceLogic != null) {
                formatLoggerServiceLogic.LJIJ("format_switch_voice_audition", map);
            }
            this.c.postValue(toMode);
        }
        FormatPlayServiceLogic formatPlayServiceLogic2 = (FormatPlayServiceLogic) this.d.getValue(this, kPropertyArr[0]);
        if (formatPlayServiceLogic2 != null) {
            c1711350uWg2 = formatPlayServiceLogic2.e;
        }
        if (toMode == formatChatMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        long jLongValue = 0;
        if (c1711350uWg2 != null && (interfaceC1162704ZyKl12 = c1711350uWg2.kl1()) != null && (value2 = interfaceC1162704ZyKl12.getValue()) != null && (formatInfo = value2.getFormatInfo()) != null) {
            formatId = formatInfo.getFormatId();
        } else {
            formatId = 0;
        }
        if (c1711350uWg2 != null && (interfaceC1162704ZyKl1 = c1711350uWg2.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && (bizRoomId = value.getBizRoomId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(bizRoomId)) != null) {
            jLongValue = longOrNull.longValue();
        }
        FormatRoomApi formatRoomApi = C1751770vZs.LIZ;
        Disposable disposableSubscribe = C1751770vZs.LIZ.switchInteractiveMode(formatId, jLongValue, toMode.getCode(), AvatarRoomRole.RoleAvatar.getCode()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS121S0100000_34(new ALambdaS19S0410000_34(this, toMode, switchSource, z2, c1711350uWg2, 2), 80), new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 721), 80));
        if (disposableSubscribe != null) {
            DisposableKt.bind(disposableSubscribe, this.f);
        }
    }
}
