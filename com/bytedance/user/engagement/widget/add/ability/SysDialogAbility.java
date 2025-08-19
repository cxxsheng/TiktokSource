package com.bytedance.user.engagement.widget.add.ability;

import X.AbstractC463020Hyz;
import X.C440780HAb;
import X.C451950Hh8;
import X.C453060Hiv;
import X.C463080Hz5;
import X.C463110Hz8;
import Y.ARunnableS149S0200000_10;
import Y.ARunnableS346S0100000_10;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.os.Build;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Observable;
import java.util.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class SysDialogAbility extends AbstractC463020Hyz implements Observer {

    /* renamed from: m, reason: collision with root package name */
    public final String f8145m;
    public SysDialogStatus n;
    public ComponentName o;

    public enum SysDialogStatus {
        CAN_SHOW,
        WAIT_FOR_SHOW,
        SHOWING,
        CLOSED
    }

    @Override // X.AbstractC463020Hyz
    public final String LJ() {
        return "SysDialog";
    }

    @Override // X.AbstractC463020Hyz
    public final String LJFF() {
        return "sys_dialog";
    }

    @Override // X.AbstractC463020Hyz
    public final String LJI() {
        return this.f8145m;
    }

    @Override // X.AbstractC463020Hyz
    public final WidgetAddAbilityType LJII() {
        return WidgetAddAbilityType.SYS_DIALOG;
    }

    @Override // X.AbstractC463020Hyz
    public final void LJIIJJI() {
        super.LJIIJJI();
        this.n = SysDialogStatus.CAN_SHOW;
    }

    public final void LJIILLIIL() {
        ComponentName componentName = this.o;
        if (componentName != null && LIZIZ(componentName, false)) {
            LJIIZILJ("confirm");
        } else {
            LJIIZILJ("cancel");
        }
        LJIIJJI();
    }

    @Override // X.AbstractC463020Hyz
    public final void LJIIIZ() {
        C463080Hz5.LIZ(this.f8145m, "[onInstallSuccess]");
        ComponentName componentName = this.f;
        if (componentName != null) {
            SysDialogStatus sysDialogStatus = SysDialogStatus.CAN_SHOW;
            Intrinsics.checkNotNullParameter(sysDialogStatus, "<set-?>");
            this.n = sysDialogStatus;
            LJIIZILJ("confirm");
            LIZ(componentName, 0, "success", true);
        }
    }

    public final void LJIILL() {
        C463080Hz5.LIZ(this.f8145m, Intrinsics.stringPlus("[fromForegroundToBackground]sysDialogStatus:", this.n));
        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
        QmiHandler.setName2(transmitHandler, "SysDialogAbility_fromForegroundToBackground");
        transmitHandler.postDelayed(new ARunnableS346S0100000_10(this, 0), 250L);
    }

    public final void LJIILJJIL() {
        C463080Hz5.LIZ(this.f8145m, Intrinsics.stringPlus("[fromBackgroundToForeground]sysDialogStatus:", this.n));
        if (this.n == SysDialogStatus.SHOWING) {
            this.n = SysDialogStatus.CLOSED;
            this.k = System.currentTimeMillis();
            ComponentName componentName = this.o;
            if (componentName != null) {
                LJIIIIZZ(componentName, 0L, new ALambdaS841S0100000_10(this, 108));
            }
            C440780HAb.LIZIZ().LIZJ(new ARunnableS346S0100000_10(this, 1), this.a.LJII());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SysDialogAbility(C453060Hiv addConfig) {
        super(addConfig);
        Intrinsics.checkNotNullParameter(addConfig, "addConfig");
        this.f8145m = "SysDialogAbility";
        this.n = SysDialogStatus.CAN_SHOW;
    }

    public final synchronized void LJIIZILJ(String str) {
        if (this.g) {
            return;
        }
        this.g = true;
        WidgetEventServiceImpl.a.onWidgetAddDialogClickEvent(this.c, "add_pop", "sys_dialog", str, this.d, this.e);
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        if (obj != null) {
            if (((Boolean) obj).booleanValue()) {
                LJIILL();
                return;
            } else {
                LJIILJJIL();
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC463020Hyz
    public final synchronized boolean LJIIL(String widgetType, ComponentName widgetComponent, String str, JSONObject jSONObject, Function3<? super WidgetAddAbilityType, ? super Integer, ? super String, Unit> function3, long j) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(widgetComponent, "widgetComponent");
        this.j = j;
        if (Build.VERSION.SDK_INT < 26) {
            C463080Hz5.LIZ(this.f8145m, "[requestAddWidget]cur ability only support after Android O");
            LIZJ(widgetComponent, 1, "os api too low", function3);
            return false;
        }
        if (!AppWidgetManager.getInstance(C463110Hz8.LIZIZ().getApplicationContext()).isRequestPinAppWidgetSupported()) {
            C463080Hz5.LIZ(this.f8145m, "[requestAddWidget]isRequestPinAppWidgetSupported is false");
            LIZJ(widgetComponent, 1, "isRequestPinAppWidgetSupported is false", function3);
            return false;
        }
        if (this.n != SysDialogStatus.CAN_SHOW) {
            C463080Hz5.LIZ(this.f8145m, "[requestAddWidget]cur is showing request dialog,please wait a moment");
            LIZJ(widgetComponent, 6, "has showing dialog,please wait", function3);
            return false;
        }
        if (this.h) {
            C463080Hz5.LJ(this.f8145m, "[requestAddWidget]cur is busy,please wait");
            LIZJ(widgetComponent, 6, "cur is busy,please wait", function3);
            return false;
        }
        LJIILIIL(widgetType, str, jSONObject, widgetComponent);
        C463080Hz5.LIZ(this.f8145m, Intrinsics.stringPlus("[requestAddWidget]curDeviceSupportSysWidgetAddDialog,request by sys api:", widgetComponent));
        C451950Hh8.f.get(new Object[0]).addObserver(this);
        this.o = widgetComponent;
        this.n = SysDialogStatus.WAIT_FOR_SHOW;
        LJIIJ(widgetComponent, function3, false);
        AppWidgetManager.getInstance(C463110Hz8.LIZIZ()).requestPinAppWidget(widgetComponent, null, null);
        C440780HAb.LIZIZ().LIZJ(new ARunnableS149S0200000_10(this, widgetComponent, 3), this.a.LIZJ());
        return true;
    }
}
