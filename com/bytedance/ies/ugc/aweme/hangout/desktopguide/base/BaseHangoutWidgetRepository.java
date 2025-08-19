package com.bytedance.ies.ugc.aweme.hangout.desktopguide.base;

import X.C0FG2;
import X.C0G0D;
import X.C441100HBh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public abstract class BaseHangoutWidgetRepository<T> implements C0FG2 {
    public final /* synthetic */ C0FG2 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public volatile List<? extends Aweme> g;
    public volatile boolean h;

    public abstract Object LIZJ(List<? extends Aweme> list, Continuation<? super T> continuation);

    @Override // X.C0FG2
    public final void LJFF(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.a.LJFF(msg, th);
    }

    @Override // X.C0FG2
    public final String LJI() {
        return this.a.LJI();
    }

    @Override // X.C0FG2
    public final AppWidgetKey LJII() {
        return this.a.LJII();
    }

    public abstract int LJIIJ();

    @Override // X.C0FG2
    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.a.log(msg);
    }

    public final List<Aweme> LJIIIZ() {
        boolean zLIZ;
        if (WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            zLIZ = HangoutWidgetProcessHelper.LIZ(HangoutWidgetProcessHelper.LIZ, this.d);
        } else {
            zLIZ = HangoutWidgetProcessHelper.LIZ(HangoutWidgetProcessHelper.LIZ, this.e);
        }
        if (C0G0D.LIZLLL(Boolean.valueOf(zLIZ))) {
            log("reset history");
            this.g = null;
            LJIIJJI(null);
        }
        Lazy lazy = HangoutWidgetUtils.LIZ;
        HangoutWidgetUtils.LJ(this, new ALambdaS839S0100000_8(this, 76), new ALambdaS839S0100000_8(this, 77));
        return this.g;
    }

    public final void LJIILIIL(List<? extends Aweme> list) {
        Object objCreateFailure;
        this.g = list;
        try {
            HangoutWidgetProcessHelper hangoutWidgetProcessHelper = HangoutWidgetProcessHelper.LIZ;
            String str = this.c;
            hangoutWidgetProcessHelper.getClass();
            HangoutWidgetProcessHelper.LJ(list, str);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.des.ba.bas125", "sehis", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LJFF("put history onFailure", thM1869exceptionOrNullimpl);
        }
        LJIIJJI(Boolean.TRUE);
    }

    public BaseHangoutWidgetRepository(C0FG2 helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.a = helper;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append('_');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("last_request_time");
        this.b = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("history_cached");
        this.c = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("history_main");
        this.d = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease);
        sb5.append("history_proc");
        this.e = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(strRelease);
        sb6.append("insert_items_whole");
        this.f = StringBuilderCache.release(sb6);
    }

    public final void LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanCache ");
        sb.append(z);
        log(StringBuilderCache.release(sb));
        HangoutWidgetProcessHelper hangoutWidgetProcessHelper = HangoutWidgetProcessHelper.LIZ;
        String key = this.b;
        hangoutWidgetProcessHelper.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
        c441100HBhLIZ.LIZJ(0L, key);
        synchronized (c441100HBhLIZ) {
            c441100HBhLIZ.LIZ();
        }
        if (!z) {
            LJIILIIL(null);
            String str = this.f;
            hangoutWidgetProcessHelper.getClass();
            HangoutWidgetProcessHelper.LIZLLL(str, false);
        }
    }

    public final void LJIIJJI(Boolean bool) {
        if (bool == null) {
            if (WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
                HangoutWidgetProcessHelper hangoutWidgetProcessHelper = HangoutWidgetProcessHelper.LIZ;
                String str = this.d;
                hangoutWidgetProcessHelper.getClass();
                HangoutWidgetProcessHelper.LIZLLL(str, false);
                return;
            }
            HangoutWidgetProcessHelper hangoutWidgetProcessHelper2 = HangoutWidgetProcessHelper.LIZ;
            String str2 = this.e;
            hangoutWidgetProcessHelper2.getClass();
            HangoutWidgetProcessHelper.LIZLLL(str2, false);
            return;
        }
        if (WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            boolean zBooleanValue = bool.booleanValue();
            HangoutWidgetProcessHelper hangoutWidgetProcessHelper3 = HangoutWidgetProcessHelper.LIZ;
            String str3 = this.e;
            hangoutWidgetProcessHelper3.getClass();
            HangoutWidgetProcessHelper.LIZLLL(str3, zBooleanValue);
            return;
        }
        boolean zBooleanValue2 = bool.booleanValue();
        HangoutWidgetProcessHelper hangoutWidgetProcessHelper4 = HangoutWidgetProcessHelper.LIZ;
        String str4 = this.d;
        hangoutWidgetProcessHelper4.getClass();
        HangoutWidgetProcessHelper.LIZLLL(str4, zBooleanValue2);
    }

    public static String LJIIIIZZ(Aweme aweme) {
        String desc;
        List<TextExtraStruct> textExtra;
        T next;
        String string;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() != 68) {
            String desc2 = aweme.getDesc();
            if (desc2 == null) {
                return "";
            }
            return desc2;
        }
        String desc3 = aweme.getDesc();
        if (desc3 != null && (desc = aweme.getDesc()) != null && (textExtra = aweme.getTextExtra()) != null && !textExtra.isEmpty()) {
            Iterator<T> it = textExtra.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    TextExtraStruct textExtraStruct = (TextExtraStruct) next;
                    if (textExtraStruct != null && 7 == textExtraStruct.getType()) {
                        break;
                    }
                } else {
                    next = (T) null;
                    break;
                }
            }
            TextExtraStruct textExtraStruct2 = next;
            if (textExtraStruct2 != null && textExtraStruct2.getStart() < textExtraStruct2.getEnd() && textExtraStruct2.getStart() >= 0 && textExtraStruct2.getEnd() <= desc.length() && (string = desc3.subSequence(textExtraStruct2.getStart(), textExtraStruct2.getEnd()).toString()) != null && string.length() != 0) {
                return string;
            }
        }
        String desc4 = aweme.getDesc();
        if (desc4 == null) {
            return "";
        }
        return desc4;
    }
}
