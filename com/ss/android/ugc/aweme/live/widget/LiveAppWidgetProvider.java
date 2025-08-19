package com.ss.android.ugc.aweme.live.widget;

import X.C1119560f8B;
import X.C1120790fAA;
import X.C1290220jZR;
import X.C266440APn;
import X.C289860BHp;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.RemoteViews;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.SpliceLabel;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.live.ILiveWidgetRemoteViewCallback;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes19.dex */
public final class LiveAppWidgetProvider {
    public final boolean LIZ;
    public final Context LIZIZ;
    public final ILiveWidgetRemoteViewCallback LIZJ;

    public final void LIZIZ(List<? extends FeedItem> list) {
        RemoteViews remoteViews = new RemoteViews(this.LIZIZ.getPackageName(), R.layout.__res_0x7f0d0041);
        FeedItem feedItem = list.get(0);
        LIZ(C266440APn.LIZ(feedItem), 1).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS248S0300000_25(this, feedItem, remoteViews, 9), 86));
    }

    public final void LIZJ(boolean z) {
        C289860BHp c289860BHp;
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        boolean zIsLiveAvailable = LiveOuterService.LLLLLLIL().isLiveAvailable();
        if (zIsLogin && zIsLiveAvailable && !ComplianceServiceProvider.teenModeService().isTeenModeON() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            if (this.LIZ) {
                c289860BHp = new C289860BHp("live_small_widget_last_refresh_ts", 0L);
            } else {
                c289860BHp = new C289860BHp("live_medium_widget_last_refresh_ts", 0L);
            }
            if (!z) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object objLIZ = c289860BHp.LIZ();
                Intrinsics.checkNotNullExpressionValue(objLIZ, "getValue(...)");
                if (jCurrentTimeMillis - ((Number) objLIZ).longValue() < 120000) {
                    return;
                }
            }
            c289860BHp.LIZIZ(Long.valueOf(System.currentTimeMillis()));
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(Live.getLiveDomain());
            ((LiveAppWidgetInfoApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).addConverterFactory(new C1290220jZR(C1119560f8B.LIZ)).build().create(LiveAppWidgetInfoApi.class)).getData("6", "live_widget-live_cover").subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 137), 86), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(430), 86));
            return;
        }
        LJFF(true, null);
    }

    public final Observable<Bitmap> LIZ(final ImageModel imageModel, final int i) {
        Observable<Bitmap> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0GaL
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Bitmap> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ImageModel imageModel2 = imageModel;
                if (imageModel2 != null && imageModel2.getUrls() != null && imageModel.getUrls().size() > 0) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(imageModel.getUrls()));
                    lightenImageRequestBuilderLoad.with(this.LIZIZ);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                    final LiveAppWidgetProvider liveAppWidgetProvider = this;
                    final int i2 = i;
                    lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0GaM
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            Context context = liveAppWidgetProvider.LIZIZ;
                            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f084347);
                            Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                            it.onNext(C468740IJp.LIZ(context, bitmapDecodeResource, i2));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            if (bitmap != null && !bitmap.isRecycled()) {
                                it.onNext(C468740IJp.LIZ(liveAppWidgetProvider.LIZIZ, bitmap, i2));
                                return;
                            }
                            Context context = liveAppWidgetProvider.LIZIZ;
                            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f084347);
                            Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                            it.onNext(C468740IJp.LIZ(context, bitmapDecodeResource, i2));
                        }
                    });
                    return;
                }
                Context context = this.LIZIZ;
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f084347);
                Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                it.onNext(C468740IJp.LIZ(context, bitmapDecodeResource, i));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0067 A[PHI: r5
      0x0067: PHI (r5v5 java.lang.String) = (r5v2 java.lang.String), (r5v6 java.lang.String) binds: [B:35:0x0065, B:33:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b A[PHI: r5
      0x006b: PHI (r5v4 java.lang.String) = (r5v2 java.lang.String), (r5v5 java.lang.String) binds: [B:35:0x0065, B:37:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.widget.RemoteViews r9, com.bytedance.android.live.base.model.feed.FeedItem r10) {
        /*
            r8 = this;
            java.lang.String r5 = "你关注的主播正在直播"
            r4 = 8
            r2 = 2131409089(0x7f0ab8c1, float:1.8439276E38)
            r1 = 2131362208(0x7f0a01a0, float:1.834419E38)
            r3 = 0
            r7 = r10
            if (r7 != 0) goto L18
            r9.setViewVisibility(r1, r4)
            r9.setViewVisibility(r2, r3)
            r9.setTextViewText(r2, r5)
        L17:
            return
        L18:
            com.bytedance.android.live.base.model.feed.WidgetGuide r0 = r7.widgetGuide
            if (r0 == 0) goto L21
            java.lang.String r0 = r0.guideText
            if (r0 == 0) goto L21
            r5 = r0
        L21:
            r9.setTextViewText(r2, r5)
            com.bytedance.android.live.base.model.feed.WidgetGuide r0 = r7.widgetGuide
            r2 = 0
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.buttonText
            if (r0 == 0) goto L75
            int r0 = r0.length()
            if (r0 <= 0) goto L75
            com.bytedance.android.live.base.model.feed.WidgetGuide r0 = r7.widgetGuide
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.buttonSchemaUrl
            if (r0 == 0) goto L75
            int r0 = r0.length()
            if (r0 <= 0) goto L75
            r9.setViewVisibility(r1, r3)
            com.bytedance.android.live.base.model.feed.WidgetGuide r0 = r7.widgetGuide
            if (r0 == 0) goto L4a
            java.lang.String r2 = r0.buttonText
        L4a:
            r9.setTextViewText(r1, r2)
            com.bytedance.android.live.base.model.feed.WidgetGuide r0 = r7.widgetGuide
            if (r0 == 0) goto L17
            java.lang.String r4 = r0.buttonSchemaUrl
            if (r4 == 0) goto L17
            android.content.Context r2 = r8.LIZIZ
            int r3 = r8.hashCode()
            com.bytedance.android.live.base.model.feed.WidgetGuide r0 = r7.widgetGuide
            if (r0 == 0) goto L63
            java.lang.String r5 = r0.buttonType
            if (r5 != 0) goto L67
        L63:
            java.lang.String r5 = ""
            if (r0 == 0) goto L6b
        L67:
            java.lang.String r6 = r0.guideTextTag
            if (r6 != 0) goto L6d
        L6b:
            java.lang.String r6 = "default"
        L6d:
            android.app.PendingIntent r0 = com.ss.android.ugc.aweme.live.widget.LiveAppWidgetJumpHelper.LIZJ(r2, r3, r4, r5, r6, r7)
            r9.setOnClickPendingIntent(r1, r0)
            return
        L75:
            r9.setViewVisibility(r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider.LJI(android.widget.RemoteViews, com.bytedance.android.live.base.model.feed.FeedItem):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e9 A[PHI: r9
      0x00e9: PHI (r9v4 java.lang.String) = (r9v1 java.lang.String), (r9v5 java.lang.String) binds: [B:46:0x00e7, B:44:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed A[PHI: r9
      0x00ed: PHI (r9v3 java.lang.String) = (r9v1 java.lang.String), (r9v4 java.lang.String) binds: [B:46:0x00e7, B:48:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(boolean r13, X.C422510Gak r14) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider.LJFF(boolean, X.0Gak):void");
    }

    public LiveAppWidgetProvider(boolean z, Context context, C1120790fAA callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = z;
        this.LIZIZ = context;
        this.LIZJ = callback;
    }

    public static void LJII(FeedItem feedItem, RemoteViews remoteViews, int i, int i2) {
        Room room;
        LabelInfo labelInfo;
        SpliceLabel spliceLabel;
        String text;
        String text2;
        LabelInfo labelInfo2;
        SpliceLabel spliceLabel2;
        if (ABManager.getInstance().getBooleanValue(true, "live_enable_dynamic_label", 31744, false) && (room = feedItem.getRoom()) != null && (labelInfo = room.dynamicLabel) != null && (spliceLabel = labelInfo.getSpliceLabel()) != null && (text = spliceLabel.getText()) != null && ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(text)) {
            remoteViews.setViewVisibility(i, 0);
            remoteViews.setViewVisibility(i2, 8);
            Room room2 = feedItem.getRoom();
            if (room2 != null && (labelInfo2 = room2.dynamicLabel) != null && (spliceLabel2 = labelInfo2.getSpliceLabel()) != null) {
                text2 = spliceLabel2.getText();
            } else {
                text2 = null;
            }
            remoteViews.setTextViewText(i, text2);
            return;
        }
        if (C266440APn.LJ(feedItem)) {
            remoteViews.setViewVisibility(i, 0);
            remoteViews.setViewVisibility(i2, 8);
        } else {
            remoteViews.setViewVisibility(i, 8);
            remoteViews.setViewVisibility(i2, 0);
        }
    }

    public final void LIZLLL(FeedItem feedItem, RemoteViews remoteViews, int i, boolean z, boolean z2) {
        String text;
        LabelInfo labelInfo;
        SpliceLabel spliceLabel;
        if (C266440APn.LJ(feedItem)) {
            Room room = feedItem.getRoom();
            if (room != null && (labelInfo = room.dynamicLabel) != null && (spliceLabel = labelInfo.getSpliceLabel()) != null) {
                text = spliceLabel.getText();
            } else {
                text = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(text, "你预约的", false, 2, null)) {
                text = "appointment";
            }
            remoteViews.setOnClickPendingIntent(i, LiveAppWidgetJumpHelper.LJ(this.LIZIZ, hashCode(), feedItem, z, z2, text));
            return;
        }
        remoteViews.setOnClickPendingIntent(i, LiveAppWidgetJumpHelper.LJIIIZ(this.LIZIZ, hashCode(), z, C266440APn.LIZJ(feedItem)));
    }
}
