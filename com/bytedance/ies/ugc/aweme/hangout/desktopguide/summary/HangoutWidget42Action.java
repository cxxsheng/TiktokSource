package com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary;

import X.C374770Efw;
import X.C374780Efx;
import android.content.Context;
import android.widget.RemoteViews;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class HangoutWidget42Action extends BaseHangoutWidgetAction<C374770Efw> {
    public static final HangoutWidget42Action l = new HangoutWidget42Action();

    public HangoutWidget42Action() {
        super(AppWidgetKey.DESKTOP_WIDGET_HANGOUT_42, AnonymousClass1.INSTANCE, AnonymousClass2.INSTANCE);
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Action$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<BaseHangoutWidgetAction<C374770Efw>, C374780Efx> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, C374780Efx.class, "<init>", "<init>(Lcom/bytedance/ies/ugc/aweme/hangout/desktopguide/base/BaseHangoutWidgetAction;)V", 0);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.0Efx] */
        @Override // kotlin.jvm.functions.Function1
        public final C374780Efx invoke(final BaseHangoutWidgetAction<C374770Efw> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new BaseHangoutWidgetBridge<C374770Efw>(p0) { // from class: X.0Efx
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(p0);
                    Intrinsics.checkNotNullParameter(p0, "action");
                }

                @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge
                public final RemoteViews LJIIIIZZ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i) {
                    Intrinsics.checkNotNullParameter(baseHangoutWidgetAction, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0028);
                    remoteViews.setOnClickPendingIntent(R.id.root_view, LIZIZ(baseHangoutWidgetAction, context, i, new String[0]));
                    return remoteViews;
                }

                @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge
                public final RemoteViews LIZJ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i, Object obj) {
                    C374770Efw content = (C374770Efw) obj;
                    Intrinsics.checkNotNullParameter(baseHangoutWidgetAction, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(content, "content");
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d151d);
                    C374760Efv c374760Efv = content.LIZ;
                    C374760Efv c374760Efv2 = content.LIZIZ;
                    remoteViews.setImageViewBitmap(R.id.m6i, c374760Efv.LIZIZ);
                    remoteViews.setTextViewText(R.id._14c_res_0x7f0ab687, c374760Efv.LIZJ);
                    remoteViews.setImageViewBitmap(R.id.m6j, c374760Efv2.LIZIZ);
                    remoteViews.setTextViewText(R.id._14d_res_0x7f0ab688, c374760Efv2.LIZJ);
                    remoteViews.setOnClickPendingIntent(R.id.root_view, LIZIZ(baseHangoutWidgetAction, context, i, new String[]{c374760Efv.LIZ, c374760Efv2.LIZ}));
                    return remoteViews;
                }

                @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge
                public final RemoteViews LJIIIZ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i, BaseHangoutWidgetBridge.ForbidType forbidType) {
                    int i2;
                    Intrinsics.checkNotNullParameter(baseHangoutWidgetAction, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(forbidType, "forbidType");
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d151e);
                    int i3 = C374810Eg0.LIZ[forbidType.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            i2 = R.string.__res_0x7f11386a;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i2 = R.string.__res_0x7f11386b;
                    }
                    remoteViews.setTextViewText(R.id.tv_desc, C817760Vvn.LJFF(i2));
                    remoteViews.setOnClickPendingIntent(R.id.root_view, LIZIZ(baseHangoutWidgetAction, context, i, new String[0]));
                    return remoteViews;
                }
            };
        }
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Action$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<BaseHangoutWidgetAction<C374770Efw>, HangoutWidget42Repository> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, HangoutWidget42Repository.class, "<init>", "<init>(Lcom/bytedance/ies/ugc/aweme/hangout/desktopguide/base/BaseHangoutWidgetAction;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final HangoutWidget42Repository invoke(BaseHangoutWidgetAction<C374770Efw> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new HangoutWidget42Repository(p0);
        }
    }
}
