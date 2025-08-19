package com.bytedance.ies.ugc.aweme.hangout.desktopguide.base;

import X.C0FG2;
import X.C464620I3t;
import android.app.PendingIntent;
import android.content.Context;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public abstract class BaseHangoutWidgetBridge<T> implements C0FG2 {
    public final BaseHangoutWidgetAction<T> a;
    public final Set<Integer> b;

    public abstract RemoteViews LIZJ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i, Object obj);

    @Override // X.C0FG2
    public final void LJFF(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.a.LJFF(msg, th);
    }

    @Override // X.C0FG2
    public final String LJI() {
        return this.a.LJI();
    }

    public abstract RemoteViews LJIIIIZZ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i);

    public abstract RemoteViews LJIIIZ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i, ForbidType forbidType);

    @Override // X.C0FG2
    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.a.log(msg);
    }

    @Override // X.C0FG2
    public final AppWidgetKey LJII() {
        return this.a.f;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ForbidType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ForbidType[] $VALUES;
        public static final ForbidType GUEST_MODE;
        public static final ForbidType TEEN_MODE;

        public static EnumEntries<ForbidType> getEntries() {
            return $ENTRIES;
        }

        public static ForbidType[] values() {
            return (ForbidType[]) $VALUES.clone();
        }

        static {
            ForbidType forbidType = new ForbidType("TEEN_MODE", 0);
            TEEN_MODE = forbidType;
            ForbidType forbidType2 = new ForbidType("GUEST_MODE", 1);
            GUEST_MODE = forbidType2;
            ForbidType[] forbidTypeArr = {forbidType, forbidType2};
            $VALUES = forbidTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(forbidTypeArr);
        }

        public static ForbidType valueOf(String str) {
            return (ForbidType) Enum.valueOf(ForbidType.class, str);
        }

        public ForbidType(String str, int i) {
        }
    }

    public BaseHangoutWidgetBridge(BaseHangoutWidgetAction<T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.a = action;
        this.b = new LinkedHashSet();
    }

    public final void LJIIJ(BaseHangoutWidgetAction action, Context context, int... widgetIds) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        for (int i : widgetIds) {
            if (!this.b.contains(Integer.valueOf(i))) {
                try {
                    objCreateFailure = LJIIIIZZ(action, context, i);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.des.ba.bas47", "udef", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    LJFF("getDefaultView", thM1869exceptionOrNullimpl);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                RemoteViews remoteViews = (RemoteViews) objCreateFailure;
                if (remoteViews != null) {
                    this.b.add(Integer.valueOf(i));
                    C464620I3t.LJ(i, remoteViews, null);
                    log("updateDefault " + i);
                }
            }
        }
    }

    public final PendingIntent LIZIZ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i, String[] aid) throws IOException {
        Intrinsics.checkNotNullParameter(baseHangoutWidgetAction, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aid, "aid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://land_tab?tabid=homepage_hangout&enter_method=");
        sb.append(LJI());
        String strRelease = StringBuilderCache.release(sb);
        BaseHangoutWidgetRepository<T> baseHangoutWidgetRepository = this.a.j;
        baseHangoutWidgetRepository.getClass();
        if (HangoutWidgetProcessHelper.LIZ(HangoutWidgetProcessHelper.LIZ, baseHangoutWidgetRepository.f)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("&insert_items_whole=true");
            strRelease = StringBuilderCache.release(sb2);
        }
        if (aid.length != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("&insert_items=");
            strRelease = ArraysKt___ArraysKt.joinToString$default(aid, Constants.ACCEPT_TIME_SEPARATOR_SP, StringBuilderCache.release(sb3), (CharSequence) null, 0, (CharSequence) null, (Function1) null, 60, (Object) null);
        }
        return baseHangoutWidgetAction.LJIILLIIL(i, context, this.a.f, strRelease, "", "widget", "click_schema_lhft_47628499a", null);
    }
}
