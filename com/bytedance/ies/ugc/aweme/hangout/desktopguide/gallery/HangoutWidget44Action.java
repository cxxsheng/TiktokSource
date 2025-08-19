package com.bytedance.ies.ugc.aweme.hangout.desktopguide.gallery;

import X.C374830Eg2;
import X.C374850Eg4;
import android.content.Context;
import android.widget.RemoteViews;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class HangoutWidget44Action extends BaseHangoutWidgetAction<C374850Eg4> {
    public static final HangoutWidget44Action l = new HangoutWidget44Action();

    public HangoutWidget44Action() {
        super(AppWidgetKey.DESKTOP_WIDGET_HANGOUT_44, AnonymousClass1.INSTANCE, AnonymousClass2.INSTANCE);
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.hangout.desktopguide.gallery.HangoutWidget44Action$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<BaseHangoutWidgetAction<C374850Eg4>, C374830Eg2> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, C374830Eg2.class, "<init>", "<init>(Lcom/bytedance/ies/ugc/aweme/hangout/desktopguide/base/BaseHangoutWidgetAction;)V", 0);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.0Eg2] */
        @Override // kotlin.jvm.functions.Function1
        public final C374830Eg2 invoke(final BaseHangoutWidgetAction<C374850Eg4> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new BaseHangoutWidgetBridge<C374850Eg4>(p0) { // from class: X.0Eg2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(p0);
                    Intrinsics.checkNotNullParameter(p0, "action");
                }

                @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge
                public final RemoteViews LJIIIIZZ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i) {
                    Intrinsics.checkNotNullParameter(baseHangoutWidgetAction, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0025);
                    remoteViews.setOnClickPendingIntent(R.id.root_view, LIZIZ(baseHangoutWidgetAction, context, i, new String[0]));
                    return remoteViews;
                }

                @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge
                public final RemoteViews LJIIIZ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i, BaseHangoutWidgetBridge.ForbidType forbidType) {
                    int i2;
                    Intrinsics.checkNotNullParameter(baseHangoutWidgetAction, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(forbidType, "forbidType");
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d151b);
                    int i3 = C374820Eg1.LIZ[forbidType.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            i2 = R.string.__res_0x7f113868;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i2 = R.string.__res_0x7f113869;
                    }
                    remoteViews.setTextViewText(R.id.tv_desc, C817760Vvn.LJFF(i2));
                    remoteViews.setOnClickPendingIntent(R.id.root_view, LIZIZ(baseHangoutWidgetAction, context, i, new String[0]));
                    return remoteViews;
                }

                @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge
                public final RemoteViews LIZJ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i, Object obj) {
                    C374850Eg4 content = (C374850Eg4) obj;
                    Intrinsics.checkNotNullParameter(baseHangoutWidgetAction, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(content, "content");
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d151a);
                    Pair<C374840Eg3, C374840Eg3> pair = content.LIZ;
                    C374840Eg3 first = pair.getFirst();
                    C374840Eg3 second = pair.getSecond();
                    Pair<C374840Eg3, C374840Eg3> pair2 = content.LIZIZ;
                    C374840Eg3 first2 = pair2.getFirst();
                    C374840Eg3 second2 = pair2.getSecond();
                    remoteViews.setImageViewBitmap(R.id.m6i, first.LIZIZ);
                    remoteViews.setTextViewText(R.id._14c_res_0x7f0ab687, first.LIZJ);
                    remoteViews.setImageViewBitmap(R.id.m6j, first2.LIZIZ);
                    remoteViews.setTextViewText(R.id._14d_res_0x7f0ab688, first2.LIZJ);
                    remoteViews.setImageViewBitmap(R.id.m6k, second2.LIZIZ);
                    remoteViews.setTextViewText(R.id._14e_res_0x7f0ab689, second2.LIZJ);
                    remoteViews.setImageViewBitmap(R.id.m6l, second.LIZIZ);
                    remoteViews.setTextViewText(R.id._14f_res_0x7f0ab68a, second.LIZJ);
                    remoteViews.setOnClickPendingIntent(R.id.root_view, LIZIZ(baseHangoutWidgetAction, context, i, new String[]{first.LIZ, first2.LIZ, second2.LIZ, second.LIZ}));
                    return remoteViews;
                }
            };
        }
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.hangout.desktopguide.gallery.HangoutWidget44Action$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<BaseHangoutWidgetAction<C374850Eg4>, HangoutWidget44Repository> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, HangoutWidget44Repository.class, "<init>", "<init>(Lcom/bytedance/ies/ugc/aweme/hangout/desktopguide/base/BaseHangoutWidgetAction;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final HangoutWidget44Repository invoke(BaseHangoutWidgetAction<C374850Eg4> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new HangoutWidget44Repository(p0);
        }
    }
}
