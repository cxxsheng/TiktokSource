package com.ss.android.ugc.aweme.campaign_impl.cross_diversion.capcut;

import X.C543230LCc;
import X.C543510LDe;
import X.InterfaceC543500LDd;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.api.CrossDiversionApi;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS41S0210000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CrossDiversionDeeplinkRouter extends BaseDeeplinkRouter {
    public static final C543510LDe Companion = new Object() { // from class: X.0LDe
    };
    public final Lazy crossDiversionApi$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public C543230LCc crossDiversionParams;
    public String diversionToken;
    public HashMap<String, String> logExtraMap;
    public String sceneId;

    private final CrossDiversionApi getCrossDiversionApi() {
        return (CrossDiversionApi) this.crossDiversionApi$delegate.getValue();
    }

    private final void doCheck(String str) {
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null && (mainActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            return;
        }
        if (!parseUri(str)) {
            CampaignLogger.INSTANCE.i("CrossDiversionDeeplinkRouter", "parseUri return");
        } else {
            CampaignLogger.INSTANCE.i("CrossDiversionDeeplinkRouter", "double check request");
            getCrossDiversionApi().doubleCheck(this.sceneId, this.diversionToken).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(mainActivity, this, 42), 17), new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(this, mainActivity, 43), 17));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:4:0x0006, B:6:0x000c, B:8:0x0051, B:10:0x0057, B:12:0x005d, B:13:0x0063, B:15:0x0068, B:17:0x006c, B:19:0x0072, B:20:0x007a, B:24:0x0082, B:25:0x008a, B:27:0x00a4, B:29:0x00bc), top: B:34:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean parseUri(java.lang.String r8) {
        /*
            r7 = this;
            r4 = 1
            java.lang.String r6 = "CrossDiversionDeeplinkRouter"
            r5 = 0
            if (r8 == 0) goto Lbc
            int r0 = r8.length()     // Catch: java.lang.Throwable -> Ld2
            if (r0 == 0) goto Lbc
            android.net.Uri r1 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> Ld2
            X.0LCc r3 = new X.0LCc     // Catch: java.lang.Throwable -> Ld2
            r3.<init>(r5)     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = "media_paths"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Ld2
            r3.LIZ = r0     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = "topics"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Ld2
            r3.LIZIZ = r0     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = "activity_video_type"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Ld2
            r3.LIZJ = r0     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = "activity_extra_json"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Ld2
            r3.LIZLLL = r0     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = "block_toast"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Ld2
            r3.LJ = r0     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = "login_title"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Ld2
            r3.LJFF = r0     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = "cross_diversion_log_extra"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Ld2
            r3.LJI = r0     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = r3.LIZ     // Catch: java.lang.Throwable -> Ld2
            if (r0 == 0) goto La4
            int r0 = r0.length()     // Catch: java.lang.Throwable -> Ld2
            if (r0 == 0) goto La4
            r7.crossDiversionParams = r3     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = r3.LJI     // Catch: java.lang.Throwable -> Ld2
            if (r0 == 0) goto L63
            java.util.HashMap r0 = X.C543580LDl.LJFF(r0)     // Catch: java.lang.Throwable -> Ld2
            r7.logExtraMap = r0     // Catch: java.lang.Throwable -> Ld2
        L63:
            X.0LCc r1 = r7.crossDiversionParams     // Catch: java.lang.Throwable -> Ld2
            r0 = 0
            if (r1 == 0) goto L7d
            java.lang.String r1 = r1.LIZLLL     // Catch: java.lang.Throwable -> Ld2
            if (r1 == 0) goto L7d
            java.util.HashMap r2 = X.C543580LDl.LJFF(r1)     // Catch: java.lang.Throwable -> Ld2
            if (r2 == 0) goto L7e
            java.lang.String r1 = "diversion_scene"
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Ld2
        L7a:
            r7.sceneId = r1     // Catch: java.lang.Throwable -> Ld2
            goto L80
        L7d:
            r2 = r0
        L7e:
            r1 = r0
            goto L7a
        L80:
            if (r2 == 0) goto L8a
            java.lang.String r0 = "diversion_token"
            java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Ld2
        L8a:
            r7.diversionToken = r0     // Catch: java.lang.Throwable -> Ld2
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE     // Catch: java.lang.Throwable -> Ld2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = "parseUri "
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld2
            X.0LCc r0 = r7.crossDiversionParams     // Catch: java.lang.Throwable -> Ld2
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Ld2
            r2.d(r6, r0)     // Catch: java.lang.Throwable -> Ld2
            return r4
        La4:
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE     // Catch: java.lang.Throwable -> Ld2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = "parseUri failed mediaPaths: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = r3.LIZ     // Catch: java.lang.Throwable -> Ld2
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Ld2
            r2.i(r6, r0)     // Catch: java.lang.Throwable -> Ld2
            return r5
        Lbc:
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE     // Catch: java.lang.Throwable -> Ld2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = "parseUri failed url: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld2
            r1.append(r8)     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Ld2
            r2.i(r6, r0)     // Catch: java.lang.Throwable -> Ld2
            return r5
        Ld2:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.cam2.cro4.cap3.cro8"
            java.lang.String r2 = "pauri"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parseUri error "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r6, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.campaign_impl.cross_diversion.capcut.CrossDiversionDeeplinkRouter.parseUri(java.lang.String):boolean");
    }

    public final boolean canAccessVideo(String str) {
        boolean z = false;
        Cursor cursor = null;
        Throwable th = null;
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_display_name", "_data"}, "_data=?", new String[]{str}, null);
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    try {
                        boolean zMoveToFirst = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst();
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                        z = zMoveToFirst;
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.cro4.cap3.cro8", "canacc2vi", "java/lang/Throwable", ProfileManager.VERSION);
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("canAccessVideo error ");
                    sb.append(th);
                    campaignLogger.e("CrossDiversionDeeplinkRouter", StringBuilderCache.release(sb));
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("canAccessVideo result: ");
                    sb2.append(z);
                    campaignLogger2.e("CrossDiversionDeeplinkRouter", StringBuilderCache.release(sb2));
                    return z;
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        CampaignLogger campaignLogger22 = CampaignLogger.INSTANCE;
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("canAccessVideo result: ");
        sb22.append(z);
        campaignLogger22.e("CrossDiversionDeeplinkRouter", StringBuilderCache.release(sb22));
        return z;
    }

    public final void enterEditPage(Context context, boolean z) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterEditPage called ");
        sb.append(context);
        campaignLogger.d("CrossDiversionDeeplinkRouter", StringBuilderCache.release(sb));
        if (context == null) {
            return;
        }
        Creation creation = CreationDslKt.creation(new ALambdaS82S0110000_12(this, z, 5));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(context);
        asyncServiceAsyncSpi.execute(new ALambdaS235S0300000_12(context, this, creation, 13));
    }

    public final void doRoute(final Context context, final boolean z) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRoute canReWard ");
        sb.append(z);
        campaignLogger.d("CrossDiversionDeeplinkRouter", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(Single.create(new SingleOnSubscribe() { // from class: X.0LDg
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<Unit> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                this.LIZ.checkLogin(context, z, new InterfaceC543500LDd() { // from class: X.0LDh
                    @Override // X.InterfaceC543500LDd
                    public final void onSuccess() {
                        emitter.onSuccess(Unit.INSTANCE);
                    }

                    @Override // X.InterfaceC543500LDd
                    public final void onFailure() {
                        emitter.onError(new Throwable("cancel login"));
                    }
                });
            }
        }).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12(this, context, 44), 7)).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS41S0210000_12(this, context, z, 0), 17), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(168), 17)), "subscribe(...)");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        if (androidx.core.content.ContextCompat.checkSelfPermission(r0, "android.permission.READ_MEDIA_VIDEO") == 0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkPermission(android.content.Context r14, X.InterfaceC543500LDd r15) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof android.app.Activity
            if (r0 == 0) goto L29
            r0 = r14
            android.app.Activity r0 = (android.app.Activity) r0
        L7:
            com.ss.android.ugc.campaign.log.CampaignLogger r4 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "checkPermission called activity = "
            r2.append(r1)
            r2.append(r14)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r1 = "CrossDiversionDeeplinkRouter"
            r4.d(r1, r2)
            if (r0 != 0) goto L2b
            java.lang.String r0 = "checkPermission activity is null"
            r4.i(r1, r0)
            r15.onFailure()
            return
        L29:
            r0 = 0
            goto L7
        L2b:
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L99
            r2 = 33
            r9 = 1
            if (r3 < r2) goto L43
            java.lang.String r2 = "android.permission.READ_MEDIA_VIDEO"
            int r2 = androidx.core.content.ContextCompat.checkSelfPermission(r0, r2)     // Catch: java.lang.Throwable -> L99
            if (r2 != 0) goto L4d
        L3a:
            java.lang.String r0 = "checkPermission permission granted"
            r4.i(r1, r0)     // Catch: java.lang.Throwable -> L99
            r15.onSuccess()     // Catch: java.lang.Throwable -> L99
            goto L4c
        L43:
            java.lang.String r2 = "android.permission.READ_EXTERNAL_STORAGE"
            int r2 = androidx.core.content.ContextCompat.checkSelfPermission(r0, r2)     // Catch: java.lang.Throwable -> L99
            if (r2 != 0) goto L4d
            goto L3a
        L4c:
            return
        L4d:
            java.lang.String r5 = "album_authorization"
            java.util.HashMap<java.lang.String, java.lang.String> r4 = r13.logExtraMap     // Catch: java.lang.Throwable -> L99
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()     // Catch: java.lang.Throwable -> L99
            java.lang.String r2 = "popup_type"
            r3.appendParam(r2, r5)     // Catch: java.lang.Throwable -> L99
            r3.appendParam(r4)     // Catch: java.lang.Throwable -> L99
            java.util.Map r3 = r3.builder()     // Catch: java.lang.Throwable -> L99
            java.lang.String r2 = "aweme_sys_popup_show"
            java.lang.String r4 = "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper"
            java.lang.String r5 = "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionMobHelper"
            java.lang.String r6 = "mobAwemeSysPopupShowEvent"
            java.lang.String r7 = "(Ljava/lang/String;Ljava/util/HashMap;)V"
            java.lang.String r8 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L99
            com.bytedance.timon.permission.storage.TimonMedia$ExtraInfo r7 = new com.bytedance.timon.permission.storage.TimonMedia$ExtraInfo     // Catch: java.lang.Throwable -> L99
            java.lang.String r8 = "bpea-cross_diversion_request_external_storage"
            r10 = 0
            r11 = 0
            r12 = r10
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L99
            r7.LIZLLL = r9     // Catch: java.lang.Throwable -> L99
            kotlin.jvm.internal.ALambdaS363S0300000_12 r3 = new kotlin.jvm.internal.ALambdaS363S0300000_12     // Catch: java.lang.Throwable -> L99
            r2 = 0
            r3.<init>(r13, r15, r14, r2)     // Catch: java.lang.Throwable -> L97
            r7.LIZIZ = r3     // Catch: java.lang.Throwable -> L97
            com.bytedance.timon.permission.storage.constant.MediaPickType r4 = com.bytedance.timon.permission.storage.constant.MediaPickType.TYPE_VIDEO     // Catch: java.lang.Throwable -> L97
            X.0LDb r3 = new X.0LDb     // Catch: java.lang.Throwable -> L97
            r3.<init>()     // Catch: java.lang.Throwable -> L97
            r2 = 74
            kotlin.jvm.internal.AFLambdaS309S0000000_12 r2 = kotlin.jvm.internal.AFLambdaS309S0000000_12.get$arr$(r2)     // Catch: java.lang.Throwable -> L97
            kotlin.jvm.internal.AFLambdaS309S0000000_12 r2 = (kotlin.jvm.internal.AFLambdaS309S0000000_12) r2     // Catch: java.lang.Throwable -> L97
            com.bytedance.timon.permission.storage.TimonMedia.withReadPermission(r0, r7, r4, r3, r2)     // Catch: java.lang.Throwable -> L97
            return
        L97:
            r5 = move-exception
            goto L9a
        L99:
            r5 = move-exception
        L9a:
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "1"
            java.lang.String r2 = "c.s.a.u.aw.cam2.cro4.cap3.cro8"
            java.lang.String r0 = "chpe"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r2, r0, r4, r3)
            r15.onFailure()
            com.ss.android.ugc.campaign.log.CampaignLogger r3 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkPermission error "
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.i(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.campaign_impl.cross_diversion.capcut.CrossDiversionDeeplinkRouter.checkPermission(android.content.Context, X.0LDd):void");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getIntent ");
        sb.append(context);
        sb.append(", ");
        sb.append(str);
        sb.append(", ");
        sb.append(bundle);
        campaignLogger.i("CrossDiversionDeeplinkRouter", StringBuilderCache.release(sb));
        doCheck(str);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open ");
        sb.append(context);
        sb.append(", ");
        sb.append(str);
        sb.append(", ");
        sb.append(bundle);
        campaignLogger.d("CrossDiversionDeeplinkRouter", StringBuilderCache.release(sb));
        doCheck(str);
        return Boolean.TRUE;
    }

    public final void checkLogin(Context context, boolean z, final InterfaceC543500LDd interfaceC543500LDd) {
        String str;
        String str2;
        String str3;
        String str4;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkLogin called ");
        sb.append(context);
        campaignLogger.d("CrossDiversionDeeplinkRouter", StringBuilderCache.release(sb));
        if (AccountProxyService.userService().isLogin()) {
            campaignLogger.d("CrossDiversionDeeplinkRouter", "checkLogin: isLogin");
            interfaceC543500LDd.onSuccess();
            return;
        }
        C543230LCc c543230LCc = this.crossDiversionParams;
        Bundle bundle = null;
        String str5 = null;
        bundle = null;
        if (c543230LCc != null) {
            str = c543230LCc.LJFF;
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str) && z) {
            Bundle bundle2 = new Bundle();
            C543230LCc c543230LCc2 = this.crossDiversionParams;
            if (c543230LCc2 != null) {
                str4 = c543230LCc2.LJFF;
            } else {
                str4 = null;
            }
            bundle2.putString("loginDesc", str4);
            C543230LCc c543230LCc3 = this.crossDiversionParams;
            if (c543230LCc3 != null) {
                str5 = c543230LCc3.LJI;
            }
            bundle2.putString("track_info", str5);
            bundle = bundle2;
        }
        HashMap<String, String> map = this.logExtraMap;
        if (map == null || (str2 = map.get("enter_from")) == null) {
            str2 = "jy_export_page";
        }
        HashMap<String, String> map2 = this.logExtraMap;
        if (map2 == null || (str3 = map2.get("enter_method")) == null) {
            str3 = str2;
        }
        AccountProxyService.showLogin(context, str2, str3, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0LDc
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                CampaignLogger.INSTANCE.d("CrossDiversionDeeplinkRouter", "checkLogin: onResultOK");
                interfaceC543500LDd.onSuccess();
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle3) {
                CampaignLogger.INSTANCE.d("CrossDiversionDeeplinkRouter", "checkLogin: onResultCancelled");
                interfaceC543500LDd.onFailure();
            }
        });
    }
}
