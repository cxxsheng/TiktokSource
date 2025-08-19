package com.bytedance.ies.ugc.aweme.hangout.desktopguide.base;

import O.O;
import X.AbstractC1113270ey2;
import X.C0FG2;
import X.C383500Eu1;
import X.C383510Eu2;
import X.C383580Eu9;
import X.C398180Fcb;
import X.C464620I3t;
import X.C840820Wrt;
import X.InterfaceC464590I3q;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetDeviceUtils;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public abstract class BaseHangoutWidgetAction<T> extends AbstractC1113270ey2 implements InterfaceC464590I3q, C0FG2 {
    public final AppWidgetKey f;
    public final BaseHangoutWidgetAction<T> g;
    public final Lazy h;
    public final BaseHangoutWidgetBridge<T> i;
    public final BaseHangoutWidgetRepository<T> j;
    public final C383500Eu1 k;

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Command {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Command[] $VALUES;
            public static final Command CHECK_SHOW;
            public static final Command INIT_REFRESH;
            public static final Command MODE_CHANGE;
            public static final Command REFRESH_FORCE;
            public final String type;

            public static EnumEntries<Command> getEntries() {
                return $ENTRIES;
            }

            public final String getType() {
                return this.type;
            }

            public static Command[] values() {
                return (Command[]) $VALUES.clone();
            }

            static {
                Command command = new Command("MODE_CHANGE", 0, "mode_change");
                MODE_CHANGE = command;
                Command command2 = new Command("REFRESH_FORCE", 1, "refresh_force");
                REFRESH_FORCE = command2;
                Command command3 = new Command("CHECK_SHOW", 2, "check_show");
                CHECK_SHOW = command3;
                Command command4 = new Command("INIT_REFRESH", 3, "init_refresh");
                INIT_REFRESH = command4;
                Command[] commandArr = {command, command2, command3, command4};
                $VALUES = commandArr;
                $ENTRIES = EnumEntriesKt.enumEntries(commandArr);
            }

            public static Command valueOf(String str) {
                return (Command) Enum.valueOf(Command.class, str);
            }

            public Command(String str, int i, String str2) {
                this.type = str2;
            }
        }
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final boolean LJJ() {
        return true;
    }

    @Override // X.C0FG2
    public final AppWidgetKey LJII() {
        return this.f;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return this.k;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return this.f;
    }

    @Override // X.C0FG2
    public final String LJI() {
        return LJII().getValue();
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        int iIntValue;
        C383580Eu9 c383580Eu9 = C383580Eu9.LIZLLL;
        c383580Eu9.getClass();
        if (HangoutWidgetDeviceUtils.LIZ()) {
            iIntValue = 0;
        } else {
            iIntValue = c383580Eu9.LJ().intValue();
        }
        long j = iIntValue;
        if (j <= 0) {
            return -1L;
        }
        return TimeUnit.MINUTES.toMillis(j);
    }

    @Override // X.C0FG2
    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Lazy lazy = HangoutWidgetUtils.LIZ;
        HangoutWidgetUtils.LIZJ(msg, LJI());
    }

    public final boolean LJJIJL(Context context) {
        boolean zIsTeenModeON;
        boolean zIsGuestMode;
        BaseHangoutWidgetBridge.ForbidType forbidType;
        Object objCreateFailure;
        HangoutWidgetProcessHelper.LIZ.getClass();
        WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
        if (widgetProcessUtil.isWidgetProcess()) {
            Lazy lazy = WidgetProcessSPHelper.LIZ;
            zIsTeenModeON = WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.TEEN_MODE);
        } else {
            zIsTeenModeON = TeenModeServiceProxy.INSTANCE.isTeenModeON();
        }
        if (widgetProcessUtil.isWidgetProcess()) {
            Lazy lazy2 = WidgetProcessSPHelper.LIZ;
            zIsGuestMode = WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.GUEST_MODE);
        } else {
            zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        }
        if (zIsTeenModeON) {
            forbidType = BaseHangoutWidgetBridge.ForbidType.TEEN_MODE;
        } else if (zIsGuestMode) {
            forbidType = BaseHangoutWidgetBridge.ForbidType.GUEST_MODE;
        } else {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureAllowShow ");
        sb.append(forbidType);
        log(StringBuilderCache.release(sb));
        this.j.LIZIZ(false);
        Lazy lazy3 = HangoutWidgetUtils.LIZ;
        AppWidgetKey appWidgetKey = this.f;
        Intrinsics.checkNotNullParameter(appWidgetKey, "<this>");
        InstallStatusUtil installStatusUtil = InstallStatusUtil.LIZ;
        Context contextLIZJ = C840820Wrt.LIZJ();
        Intrinsics.checkNotNullExpressionValue(contextLIZJ, "getAppContext(...)");
        installStatusUtil.getClass();
        int[] iArrLJ = InstallStatusUtil.LJ(contextLIZJ, appWidgetKey);
        BaseHangoutWidgetBridge<T> baseHangoutWidgetBridge = this.i;
        BaseHangoutWidgetAction<T> action = this.g;
        int[] widgetIds = Arrays.copyOf(iArrLJ, iArrLJ.length);
        baseHangoutWidgetBridge.getClass();
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(forbidType, "forbidType");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        for (int i : widgetIds) {
            try {
                objCreateFailure = baseHangoutWidgetBridge.LJIIIZ(action, context, i, forbidType);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.des.ba.bas47", "ufor7", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                baseHangoutWidgetBridge.LJFF("getForbidView", thM1869exceptionOrNullimpl);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            RemoteViews remoteViews = (RemoteViews) objCreateFailure;
            if (remoteViews != null) {
                baseHangoutWidgetBridge.b.add(Integer.valueOf(i));
                C464620I3t.LJ(i, remoteViews, null);
                baseHangoutWidgetBridge.log("updateForbid " + i);
            }
        }
        return false;
    }

    @Override // X.InterfaceC464590I3q
    public final void onReceive(Context context, Intent intent) {
        C383510Eu2.LIZIZ(context, intent);
    }

    @Override // X.InterfaceC464590I3q
    public final void LJIIJ(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC464590I3q
    public final void LJIIJJI(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        log("onDisabled");
        Lazy lazy = HangoutWidgetUtils.LIZ;
        HangoutWidgetUtils.LJFF(new BaseHangoutWidgetAction$onDisabled$1(this, null));
    }

    @Override // X.C0FG2
    public final void LJFF(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLJI = LJI();
        if (th != null) {
            LogLevel logLevel = LogLevel.VERBOSE;
            new StringBuilder();
            EnsureManager.ensureNotReachHere(th, O.C(strLJI, ": ", msg));
        } else {
            LogLevel logLevel2 = LogLevel.VERBOSE;
            new StringBuilder();
            EnsureManager.ensureNotReachHere(O.C(strLJI, ": ", msg));
        }
    }

    public final void LJJIJLIJ(Context context, int[] iArr) {
        if (!LJJIJL(context)) {
            return;
        }
        BaseHangoutWidgetRepository<T> baseHangoutWidgetRepository = this.j;
        ALambdaS231S0300000_8 aLambdaS231S0300000_8 = new ALambdaS231S0300000_8((BaseHangoutWidgetAction) this, context, (Context) iArr, (int[]) 12);
        baseHangoutWidgetRepository.getClass();
        if (baseHangoutWidgetRepository.h) {
            baseHangoutWidgetRepository.log("fetchContent requestRunning");
            return;
        }
        baseHangoutWidgetRepository.h = true;
        Lazy lazy = HangoutWidgetUtils.LIZ;
        HangoutWidgetUtils.LIZ(new BaseHangoutWidgetRepository$fetchContent$1(baseHangoutWidgetRepository, aLambdaS231S0300000_8, null));
    }

    @Override // X.InterfaceC464590I3q
    public final void LIZIZ(Context context, Bundle bundle, int[] iArr) {
        C383510Eu2.LIZ(context, iArr);
    }

    @Override // X.InterfaceC464590I3q
    public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        C383510Eu2.LIZJ(context, widgetIds);
        log("onUpdate");
        Lazy lazy = HangoutWidgetUtils.LIZ;
        HangoutWidgetUtils.LJFF(new BaseHangoutWidgetAction$onUpdate$1(this, context, widgetIds, null));
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Eu1] */
    public BaseHangoutWidgetAction(AppWidgetKey widgetKeyType, Function1<? super BaseHangoutWidgetAction<T>, ? extends BaseHangoutWidgetBridge<T>> bridge, Function1<? super BaseHangoutWidgetAction<T>, ? extends BaseHangoutWidgetRepository<T>> repository) {
        Intrinsics.checkNotNullParameter(widgetKeyType, "widgetKeyType");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.f = widgetKeyType;
        this.g = this;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 74));
        this.i = bridge.invoke(this);
        this.j = repository.invoke(this);
        this.k = new C398180Fcb(this) { // from class: X.0Eu1
            public final /* synthetic */ BaseHangoutWidgetAction<T> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                this.b = this;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIJ(Context context, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.b.g.getClass();
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIJJI(Context context, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.b.g.LJIIJJI(context, bundle);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                C383510Eu2.LIZIZ(context, intent);
                this.b.g.getClass();
                C383510Eu2.LIZIZ(context, intent);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.LIZJ(context, i, bundle);
                this.b.g.LIZJ(context, i, bundle);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                C383510Eu2.LIZ(context, widgetIds);
                this.b.g.getClass();
                C383510Eu2.LIZ(context, widgetIds);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                C383510Eu2.LIZJ(context, widgetIds);
                this.b.g.LJIIIZ(context, bundle, widgetIds);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIIZZ(int i, Context context, Bundle bundle, String addWidgetType) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
                super.LJIIIIZZ(i, context, bundle, addWidgetType);
                this.b.g.LJIIIIZZ(i, context, bundle, addWidgetType);
            }
        };
    }

    @Override // X.InterfaceC464590I3q
    public final void LIZJ(Context context, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDelete ");
        sb.append(i);
        log(StringBuilderCache.release(sb));
        Lazy lazy = HangoutWidgetUtils.LIZ;
        HangoutWidgetUtils.LJFF(new BaseHangoutWidgetAction$onDelete$1(this, i, null));
    }

    @Override // X.InterfaceC464590I3q
    public final void LJIIIIZZ(int i, Context context, Bundle bundle, String addWidgetType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInstalled ");
        sb.append(i);
        log(StringBuilderCache.release(sb));
        Lazy lazy = HangoutWidgetUtils.LIZ;
        HangoutWidgetUtils.LJFF(new BaseHangoutWidgetAction$onInstalled$1(this, context, i, null));
    }
}
