package com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance;

import X.C374740Eft;
import X.C374790Efy;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableKt;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetDeviceUtils;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class HangoutWidget22Action extends BaseHangoutWidgetAction<C374740Eft> {
    public static final HangoutWidget22Action l = new HangoutWidget22Action();

    public HangoutWidget22Action() {
        super(AppWidgetKey.DESKTOP_WIDGET_HANGOUT_22, AnonymousClass1.INSTANCE, AnonymousClass2.INSTANCE);
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Action$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<BaseHangoutWidgetAction<C374740Eft>, C374790Efy> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, C374790Efy.class, "<init>", "<init>(Lcom/bytedance/ies/ugc/aweme/hangout/desktopguide/base/BaseHangoutWidgetAction;)V", 0);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.0Efy] */
        @Override // kotlin.jvm.functions.Function1
        public final C374790Efy invoke(final BaseHangoutWidgetAction<C374740Eft> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new BaseHangoutWidgetBridge<C374740Eft>(p0) { // from class: X.0Efy
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(p0);
                    Intrinsics.checkNotNullParameter(p0, "action");
                }

                @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge
                public final RemoteViews LJIIIIZZ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i) {
                    int i2;
                    Intrinsics.checkNotNullParameter(baseHangoutWidgetAction, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    int iIntValue = C383570Eu8.LIZLLL.LJ().intValue();
                    if (iIntValue == 1 || (iIntValue != 2 && HangoutWidgetDeviceUtils.LIZ())) {
                        i2 = R.layout.__res_0x7f0d1512;
                    } else if (C383530Eu4.LIZLLL.LJII(this.a.f)) {
                        i2 = R.layout.__res_0x7f0d0024;
                    } else {
                        i2 = R.layout.__res_0x7f0d1511;
                    }
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), i2);
                    remoteViews.setOnClickPendingIntent(R.id.root_view, LIZIZ(baseHangoutWidgetAction, context, i, new String[0]));
                    return remoteViews;
                }

                @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge
                public final RemoteViews LIZJ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i, Object obj) {
                    int i2;
                    boolean z;
                    C374740Eft content = (C374740Eft) obj;
                    Intrinsics.checkNotNullParameter(baseHangoutWidgetAction, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(content, "content");
                    int iIntValue = C383570Eu8.LIZLLL.LJ().intValue();
                    if (iIntValue == 1 || (iIntValue != 2 && HangoutWidgetDeviceUtils.LIZ())) {
                        i2 = R.layout.__res_0x7f0d1518;
                    } else if (C383530Eu4.LIZLLL.LJII(this.a.f)) {
                        i2 = R.layout.__res_0x7f0d1517;
                    } else {
                        i2 = R.layout.__res_0x7f0d1516;
                    }
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), i2);
                    int iIntValue2 = C383560Eu7.LIZLLL.LJ().intValue();
                    if (iIntValue2 == 1 || (iIntValue2 != 2 && HangoutWidgetDeviceUtils.LIZ())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        remoteViews.setViewVisibility(R.id.tv_desc, 8);
                        remoteViews.setViewVisibility(R.id.nil, 8);
                    } else {
                        remoteViews.setViewVisibility(R.id.tv_desc, 0);
                        remoteViews.setViewVisibility(R.id.nil, 0);
                    }
                    C374750Efu c374750Efu = content.LIZ;
                    remoteViews.setImageViewBitmap(R.id.iv_image, c374750Efu.LIZIZ);
                    remoteViews.setTextViewText(R.id.tv_desc, c374750Efu.LIZJ);
                    remoteViews.setOnClickPendingIntent(R.id.root_view, LIZIZ(baseHangoutWidgetAction, context, i, new String[]{c374750Efu.LIZ}));
                    return remoteViews;
                }

                @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge
                public final RemoteViews LJIIIZ(BaseHangoutWidgetAction baseHangoutWidgetAction, Context context, int i, BaseHangoutWidgetBridge.ForbidType forbidType) {
                    int i2;
                    int i3;
                    int i4;
                    Bitmap bitmap;
                    int iLIZJ;
                    int iLIZJ2;
                    int iLIZJ3;
                    Intrinsics.checkNotNullParameter(baseHangoutWidgetAction, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(forbidType, "forbidType");
                    C383570Eu8 c383570Eu8 = C383570Eu8.LIZLLL;
                    int iIntValue = c383570Eu8.LJ().intValue();
                    if (iIntValue == 1 || (iIntValue != 2 && HangoutWidgetDeviceUtils.LIZ())) {
                        i2 = R.layout.__res_0x7f0d1515;
                    } else if (C383530Eu4.LIZLLL.LJII(this.a.f)) {
                        i2 = R.layout.__res_0x7f0d1514;
                    } else {
                        i2 = R.layout.__res_0x7f0d1513;
                    }
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), i2);
                    int iIntValue2 = c383570Eu8.LJ().intValue();
                    if (iIntValue2 != 1 && (iIntValue2 == 2 || !HangoutWidgetDeviceUtils.LIZ())) {
                        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0823eb);
                        Bitmap bitmapLIZIZ = null;
                        if (drawable != null) {
                            bitmap = DrawableKt.toBitmap(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), null);
                        } else {
                            bitmap = null;
                        }
                        C383530Eu4 c383530Eu4 = C383530Eu4.LIZLLL;
                        if (c383530Eu4.LJII(this.a.f)) {
                            iLIZJ = C817760Vvn.LIZJ(R.dimen.__res_0x7f070614);
                            iLIZJ2 = (int) (iLIZJ / c383530Eu4.LJFF(this.a.f));
                            iLIZJ3 = C817760Vvn.LIZJ(R.dimen.__res_0x7f070042);
                        } else {
                            iLIZJ = C817760Vvn.LIZJ(R.dimen.__res_0x7f070082);
                            iLIZJ2 = C817760Vvn.LIZJ(R.dimen.__res_0x7f07007d);
                            iLIZJ3 = C817760Vvn.LIZJ(R.dimen.__res_0x7f07007f);
                        }
                        if (bitmap != null) {
                            Lazy lazy = HangoutWidgetUtils.LIZ;
                            bitmapLIZIZ = HangoutWidgetUtils.LIZIZ(iLIZJ, bitmap, iLIZJ2, iLIZJ3);
                        }
                        if (bitmapLIZIZ != null) {
                            remoteViews.setImageViewBitmap(R.id.b1, bitmapLIZIZ);
                        } else {
                            remoteViews.setImageViewResource(R.id.b1, R.drawable.__res_0x7f0823ec);
                        }
                    }
                    int i5 = C374800Efz.LIZ[forbidType.ordinal()];
                    if (i5 != 1) {
                        if (i5 == 2) {
                            i3 = R.string.__res_0x7f113866;
                            i4 = R.drawable.__res_0x7f0823dc;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i3 = R.string.__res_0x7f113867;
                        i4 = R.drawable.__res_0x7f0823dd;
                    }
                    int iIntValue3 = c383570Eu8.LJ().intValue();
                    if (iIntValue3 != 1 && (iIntValue3 == 2 || !HangoutWidgetDeviceUtils.LIZ())) {
                        remoteViews.setImageViewResource(R.id.iv_image, i4);
                    }
                    remoteViews.setTextViewText(R.id.tv_desc, C817760Vvn.LJFF(i3));
                    remoteViews.setOnClickPendingIntent(R.id.root_view, LIZIZ(baseHangoutWidgetAction, context, i, new String[0]));
                    return remoteViews;
                }
            };
        }
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Action$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<BaseHangoutWidgetAction<C374740Eft>, HangoutWidget22Repository> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, HangoutWidget22Repository.class, "<init>", "<init>(Lcom/bytedance/ies/ugc/aweme/hangout/desktopguide/base/BaseHangoutWidgetAction;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final HangoutWidget22Repository invoke(BaseHangoutWidgetAction<C374740Eft> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new HangoutWidget22Repository(p0);
        }
    }
}
