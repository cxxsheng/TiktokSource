package com.ss.android.ugc.aweme.commerce.sdk.anchor;

import X.C08X5;
import X.C0YR2;
import X.C1025690cgm;
import X.C1027210cjE;
import X.C1027230cjG;
import X.C1027310cjO;
import X.C1027390cjW;
import X.C1994307ko;
import X.C341760DLf;
import X.C342540DOf;
import X.C562730LvQ;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.image.IECImageService;
import com.bytedance.android.ec.common.api.inflow.AnchorBenefitResponse;
import com.bytedance.android.ec.common.api.inflow.AnchorBenefitToast;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService;
import com.ss.android.ugc.aweme.commerce.model.AnchorBenefitConfig;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.ShopAnchorService;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.api.ApplyAnchorRedPacketResponse;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.api.IAnchorRedPacketApi;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS133S1200000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ShopAnchorService implements IShopAnchorService {
    public static final HashSet<String> LIZ = SetsKt__SetsKt.hashSetOf("red_packet_apply", "red_packet_can_use");
    public static volatile ShopAnchorService LIZIZ;

    public static ShopAnchorService LJII() {
        if (LIZIZ == null) {
            synchronized (ShopAnchorService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShopAnchorService();
                }
            }
        }
        return LIZIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:264:0x068e, code lost:
    
        if (r16 != null) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0694, code lost:
    
        if (r16.hasNext() != r10) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0696, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0699, code lost:
    
        if (r1 == false) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x069b, code lost:
    
        r12 = r16.next();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r12, "null cannot be cast to non-null type kotlin.String");
        r12 = r12;
        r11 = r4.optString(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x06a8, code lost:
    
        if (r11 != null) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x06aa, code lost:
    
        r11 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x06b1, code lost:
    
        if (android.text.TextUtils.equals(r12, "entrance_info") != false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x06b3, code lost:
    
        r0.put(r12, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x06b7, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x06c7, code lost:
    
        r1 = r66.getCommerceTracker();
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x06cb, code lost:
    
        if (r1 == null) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x06cd, code lost:
    
        r12 = X.C1027390cjW.LJ(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x06d1, code lost:
    
        if (r12 == null) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x06d3, code lost:
    
        r16 = r12.keys();
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x06d7, code lost:
    
        if (r16 == null) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x06dd, code lost:
    
        if (r16.hasNext() != r10) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x06df, code lost:
    
        r4 = r16.next();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4, "null cannot be cast to non-null type kotlin.String");
        r4 = r4;
        r1 = r12.optString(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x06ec, code lost:
    
        if (r1 != null) goto L415;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x06ee, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x06ef, code lost:
    
        r0.put(r4, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x06fb, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r73, "order_center", false, 2, null) != false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0703, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r73, "xtab_homepage", false, 2, null) != false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x070b, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r73, "guessyoulike_", false, 2, null) == false) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x070d, code lost:
    
        if (r6 == null) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x070f, code lost:
    
        r11 = r6.getString("draw_order");
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0715, code lost:
    
        if (r11 == null) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x071b, code lost:
    
        if (r11.length() == 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x071d, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0720, code lost:
    
        if (r1 != false) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0728, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r11, "0") != false) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x072a, code lost:
    
        r11 = new kotlin.Pair[r10];
        r11[0] = kotlin.TuplesKt.to("action_type", "slide");
        r6.putAll(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0737, code lost:
    
        r6.getEntranceInfoString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x073a, code lost:
    
        r48 = r67.getPromotionId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x073e, code lost:
    
        if (r48 != null) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0740, code lost:
    
        r48 = r67.getPromotionId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0744, code lost:
    
        if (r48 != null) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0746, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0747, code lost:
    
        r11 = new kotlin.Pair[2];
        r11[0] = kotlin.TuplesKt.to("action_type", "click");
        r11[r10] = kotlin.TuplesKt.to("draw_order", "0");
        r6.putAll(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x075f, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0761, code lost:
    
        if (r6 == null) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0763, code lost:
    
        r11 = new kotlin.Pair[r10];
        r11[0] = kotlin.TuplesKt.to("video_action_type", r22.getEnterMethodValue());
        r6.putAll(r11);
        r1 = r22.drawOrderSearch;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0778, code lost:
    
        if (r1 == null) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0782, code lost:
    
        if (r1.longValue() == (-1)) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0784, code lost:
    
        r11 = new kotlin.Pair[r10];
        r11[0] = kotlin.TuplesKt.to("draw_order_search", r22.drawOrderSearch);
        r6.putAll(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0795, code lost:
    
        if (r61 == null) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x079c, code lost:
    
        if (r61.LJIIIIZZ() != 7) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x079e, code lost:
    
        r1 = r61.LJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x07a2, code lost:
    
        if (r1 == null) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x07a8, code lost:
    
        if (X.C1027390cjW.LIZ(r1) != r10) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x07aa, code lost:
    
        r0 = r61.LJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x07ae, code lost:
    
        if (r6 == null) goto L334;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x07b0, code lost:
    
        r2 = r6.getEntranceInfoString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x07b4, code lost:
    
        r1 = X.C1027390cjW.LJ(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x07b8, code lost:
    
        if (r0 == null) goto L430;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x07ba, code lost:
    
        r6 = android.net.Uri.parse(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x07c2, code lost:
    
        if (r6.isHierarchical() == false) goto L431;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x07c4, code lost:
    
        r5 = new org.json.JSONArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x07cd, code lost:
    
        if (r1 == null) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x07cf, code lost:
    
        r3 = kotlin.collections.MapsKt__MapsKt.toMutableMap(com.bytedance.android.btm.api.util.BtmExtKt.toMap(r1));
        r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r66);
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x07db, code lost:
    
        if (r0 == null) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x07dd, code lost:
    
        r0 = r0.getCreativeId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x07e1, code lost:
    
        if (r0 == null) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x07e3, code lost:
    
        r1 = r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x07e7, code lost:
    
        if (r1 == null) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x07e9, code lost:
    
        r3.put("creative_id", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x07ee, code lost:
    
        r2 = new org.json.JSONObject();
        r1 = new org.json.JSONArray();
        r1.put("track.client.entrance_info");
        r1.put("api.sku.entrance_info");
        r2.put("to", r1);
        r2.put("data", com.bytedance.android.shopping.anchorv3.utils.GsonUtil.toJson(r3));
        r5.put(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x080f, code lost:
    
        r3 = X.C612560Ntb.LIZ(X.C1067800dmh.LIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r66)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x081b, code lost:
    
        if (r3 == null) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x081d, code lost:
    
        r2 = new org.json.JSONObject();
        r1 = new org.json.JSONArray();
        r1.put("url.order.ad_log");
        r2.put("to", r1);
        r2.put("data", com.bytedance.android.shopping.anchorv3.utils.GsonUtil.toJson(r3));
        r5.put(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0839, code lost:
    
        r4 = r6.buildUpon().clearQuery();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "clearQuery(...)");
        r3 = r6.getQueryParameterNames().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0854, code lost:
    
        if (r3.hasNext() == false) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0856, code lost:
    
        r1 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0860, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, "pass_through") != false) goto L419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0862, code lost:
    
        r4.appendQueryParameter(r1, r6.getQueryParameter(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x086a, code lost:
    
        r4.appendQueryParameter("pass_through", r5.toString());
        com.bytedance.router.SmartRouter.buildRoute(r18, r4.build().toString()).open();
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x0882, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x0883, code lost:
    
        r39 = X.C1027380cjV.LIZ(r73, r66, r71, r14);
        r43 = !r39;
        r1 = (com.bytedance.android.ec.host.api.service.IECHostService) com.bytedance.android.ec.sdk.ECSdk.INSTANCE.getService(com.bytedance.android.ec.host.api.service.IECHostService.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x0895, code lost:
    
        if (r1 == null) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0897, code lost:
    
        r2 = java.lang.Boolean.valueOf(r1.getRecommendStatus());
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x089f, code lost:
    
        if (r61 == null) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x08a6, code lost:
    
        if (r61.LJIIIIZZ() != 6) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x08ae, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, java.lang.Boolean.TRUE) == false) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x08b0, code lost:
    
        com.bytedance.router.SmartRouter.buildRoute(r18, r61.LJ()).open();
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x08bd, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x08be, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x08c0, code lost:
    
        r2 = new X.C1033470ctK(com.bytedance.android.ec.model.plugin.ECEntryType.ON_CLICK_EVENT, r73, r70, 24);
        r4 = com.bytedance.android.btm.api.BtmSDK.INSTANCE;
        r10 = com.bytedance.android.btm.api.model.PageFinder.via(r65);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, "via(...)");
        r3 = new com.bytedance.android.bcm.api.model.BcmParams();
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x08db, code lost:
    
        if (r5 == null) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x08dd, code lost:
    
        r3.put("search_params", r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x08e0, code lost:
    
        r1 = r67.getTrackParam();
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x08e4, code lost:
    
        if (r1 == null) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x08e6, code lost:
    
        r11 = com.bytedance.commerce.base.json.JsonUtilKt.toJsonObject(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x08ea, code lost:
    
        if (r11 == null) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x08ec, code lost:
    
        r1 = r11.optString("standard_chain_param");
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x08f2, code lost:
    
        X.C617300O2z.LIZ(r3, r1);
        r1 = com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x08f9, code lost:
    
        if (r1 == null) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x08fb, code lost:
    
        r1.appendStandardBcmParams(r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x08fe, code lost:
    
        r41 = r4.createJumpSourceBtmToken(r80, r10, r3);
        r45 = X.C1690690tzM.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x090c, code lost:
    
        if ((r18 instanceof android.app.Activity) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x090e, code lost:
    
        r3 = (android.app.Activity) r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0912, code lost:
    
        com.bytedance.android.ec.sdk.ECSdk.LIZ(r3, r2, new com.ss.android.ugc.aweme.commerce.sdk.anchor.ShopAnchorService$onAnchorClick$7(r66, r73, r18, r6, r0, r32, r71, r67, r78, r70, r14, r39, r74, r41, r79, r43, r82, r45));
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0936, code lost:
    
        if (r39 == false) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0938, code lost:
    
        r1 = new X.RunnableC1025790cgw(r64, r66, r67, r48, r73);
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x094d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r21, com.bytedance.common.profilesdk.ProfileManager.VERSION) == false) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x094f, code lost:
    
        com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getIOExecutor().execute(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0956, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0957, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0959, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x095b, code lost:
    
        r1.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x095e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:?, code lost:
    
        return;
     */
    /* JADX WARN: Path cross not found for [B:265:0x0690, B:276:0x06b7], limit reached: 435 */
    /* JADX WARN: Path cross not found for [B:276:0x06b7, B:265:0x0690], limit reached: 435 */
    /* JADX WARN: Removed duplicated region for block: B:243:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x06c3  */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:274:0x06b1 -> B:265:0x0690). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:275:0x06b3 -> B:265:0x0690). Please report as a decompilation issue!!! */
    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final android.view.View r65, final com.ss.android.ugc.aweme.feed.model.Aweme r66, final com.ss.android.ugc.aweme.commerce.model.SimplePromotion r67, final java.lang.String r68, org.json.JSONObject r69, final java.lang.String r70, final java.lang.String r71, java.lang.String r72, final java.lang.String r73, final X.C1025820cgz r74, final long r75, final java.lang.String r77, final boolean r78, final com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener r79, final java.lang.String r80, final java.util.Map<java.lang.String, java.lang.String> r81, final java.lang.Boolean r82) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.ShopAnchorService.LIZLLL(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.commerce.model.SimplePromotion, java.lang.String, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, java.lang.String, X.0cgz, long, java.lang.String, boolean, com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener, java.lang.String, java.util.Map, java.lang.Boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public final boolean LJFF() {
        return C08X5.LIZIZ();
    }

    public static JSONObject LJI(Activity activity, Aweme aweme, String str) throws JSONException {
        FeedParam feedParamLIZ;
        JSONObject jSONObjectLIZJ;
        String eventType;
        String strOptString;
        String strOptString2 = null;
        if (activity != null) {
            C1994307ko.b.getClass();
            feedParamLIZ = C562730LvQ.LIZ(activity);
        } else {
            feedParamLIZ = null;
        }
        if (activity != null) {
            jSONObjectLIZJ = EventTrackingUtils.getSearchParamsFromPipeline(aweme, activity);
        } else {
            jSONObjectLIZJ = null;
        }
        if (feedParamLIZ != null) {
            eventType = feedParamLIZ.getEventType();
        } else {
            eventType = null;
        }
        Map<String, String> mapLIZLLL = C0YR2.LIZLLL(aweme, str, eventType);
        if (jSONObjectLIZJ != null) {
            strOptString = jSONObjectLIZJ.optString("search_id", "");
        } else {
            strOptString = null;
        }
        if (C1027390cjW.LIZ(strOptString)) {
            if (activity != null) {
                jSONObjectLIZJ = EventTrackingUtils.LIZJ(activity, aweme, str);
            } else {
                jSONObjectLIZJ = null;
            }
            try {
                HashMap map = (HashMap) mapLIZLLL;
                if (C1027390cjW.LIZ((String) map.get("search_id")) && jSONObjectLIZJ != null) {
                    jSONObjectLIZJ.put("search_id", map.get("search_id"));
                }
                if (jSONObjectLIZJ != null) {
                    strOptString2 = jSONObjectLIZJ.optString("search_result_id");
                }
                if (TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty((CharSequence) map.get("search_result_id")) && jSONObjectLIZJ != null) {
                    jSONObjectLIZJ.put("search_result_id", map.get("search_result_id"));
                }
                if (jSONObjectLIZJ != null) {
                    jSONObjectLIZJ.put("search_method", "video_anchor");
                    return jSONObjectLIZJ;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.sho15", "con6seapar", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return jSONObjectLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public final void LIZIZ(Aweme aweme, SimplePromotion simplePromotion, String ecomEntranceForm, String str) {
        String str2;
        int i;
        Intrinsics.checkNotNullParameter(ecomEntranceForm, "ecomEntranceForm");
        if (aweme != null) {
            C1025690cgm c1025690cgm = new C1025690cgm("selling_pt_show");
            c1025690cgm.LJ = aweme.getAid();
            c1025690cgm.LJFF = aweme.getAuthorUid();
            c1025690cgm.LJIIJJI = simplePromotion.getProductId();
            c1025690cgm.LJIIIZ = Integer.valueOf(aweme.getFollowStatus());
            c1025690cgm.LJI = simplePromotion.getPromotionId();
            c1025690cgm.LJII = Long.valueOf(simplePromotion.getPromotionSource());
            c1025690cgm.LJIIIIZZ = str;
            c1025690cgm.LJIIJ = ecomEntranceForm;
            String requestId = aweme.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            c1025690cgm.LJIIL = requestId;
            if (aweme.getAwemeType() == 68) {
                str2 = "pic_word";
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
            c1025690cgm.LJIILIIL = str2;
            if (simplePromotion.getPersonalInfoList() != null && (!r0.isEmpty())) {
                i = 1;
            } else {
                i = 0;
            }
            c1025690cgm.LJIILJJIL = i;
            c1025690cgm.LJIILLIIL = str;
            c1025690cgm.LJIILL = simplePromotion.getSellingPtInfoStr();
            c1025690cgm.LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public final void LIZ(Aweme aweme, SimplePromotion simplePromotion, String productTag, String ecomEntranceForm, String ecomGroupType, String str, String str2, Map<String, String> map) {
        Integer type;
        String string;
        Intrinsics.checkNotNullParameter(productTag, "productTag");
        Intrinsics.checkNotNullParameter(ecomEntranceForm, "ecomEntranceForm");
        Intrinsics.checkNotNullParameter(ecomGroupType, "ecomGroupType");
        if (aweme != null && simplePromotion != null) {
            C1027210cjE c1027210cjE = new C1027210cjE();
            c1027210cjE.LJIIL = simplePromotion.getPromotionId();
            c1027210cjE.LJIILIIL = Long.valueOf(simplePromotion.getPromotionSource());
            c1027210cjE.LJIILL = str;
            c1027210cjE.LJ = aweme.getAid();
            c1027210cjE.LJFF = aweme.getAuthorUid();
            c1027210cjE.LJIILLIIL = Integer.valueOf(aweme.getFollowStatus());
            c1027210cjE.LJIIIZ = simplePromotion.getProductId();
            c1027210cjE.LJIIIIZZ = ecomEntranceForm;
            String requestId = aweme.getRequestId();
            String str3 = "";
            if (requestId == null) {
                requestId = "";
            }
            c1027210cjE.LJIIJJI = requestId;
            c1027210cjE.LJIILJJIL = ecomGroupType;
            HashMap map2 = new HashMap();
            if (str2 != null) {
                map2.put("btm_id", str2);
            }
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    map2.put(key, value);
                }
            }
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null && (type = anchorInfo.getType()) != null && (string = type.toString()) != null) {
                str3 = string;
            }
            map2.put("anchor_type", str3);
            map2.put("tag_show_scene", UGCMonitor.TYPE_VIDEO);
            map2.put("tag_show_page_position", ecomEntranceForm);
            map2.put("product_tag", productTag);
            c1027210cjE.LIZLLL(map2);
            c1027210cjE.LJI();
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [X.0cl3] */
    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public final void LJ(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, String str7, Aweme aweme) {
        boolean z;
        String str8;
        String str9;
        String str10;
        Observable<ApplyAnchorRedPacketResponse> observableSubscribeOn;
        Observable<ApplyAnchorRedPacketResponse> observableObserveOn;
        String str11;
        String str12;
        Observable<AnchorBenefitResponse> observableSubscribeOn2;
        Observable<AnchorBenefitResponse> observableObserveOn2;
        AnchorBenefitConfig benefitConfig;
        SimplePromotion promotion;
        AnchorBenefitConfig benefitConfig2;
        String benefitParam = null;
        C342540DOf.LIZLLL = null;
        C342540DOf.LIZJ = null;
        C342540DOf.LIZIZ = false;
        C341760DLf.LIZ = null;
        C341760DLf.LIZIZ = ULong.m2034boximpl(0L);
        C341760DLf.LIZJ = ULong.m2034boximpl(0L);
        C341760DLf.LIZLLL = null;
        C341760DLf.LJ = null;
        if (str != null && str.length() != 0) {
            if (aweme != null && (promotion = aweme.getPromotion()) != null && (benefitConfig2 = promotion.getBenefitConfig()) != null && benefitConfig2.getSwitch()) {
                z = true;
            } else {
                z = false;
            }
            String str13 = "";
            if (z) {
                SimplePromotion promotion2 = aweme.getPromotion();
                if (promotion2 != null && (benefitConfig = promotion2.getBenefitConfig()) != null) {
                    benefitParam = benefitConfig.getBenefitParam();
                }
                IAnchorRedPacketApi.LIZ.getClass();
                IAnchorRedPacketApi iAnchorRedPacketApi = C1027310cjO.LIZIZ;
                if (iAnchorRedPacketApi != null) {
                    if (str2 == null) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    if (str3 == null) {
                        str12 = "";
                    } else {
                        str12 = str3;
                    }
                    if (str4 != null) {
                        str13 = str4;
                    }
                    Observable<AnchorBenefitResponse> videoAnchorBenefit = iAnchorRedPacketApi.getVideoAnchorBenefit(str, str11, str12, str13, benefitParam);
                    if (videoAnchorBenefit != null && (observableSubscribeOn2 = videoAnchorBenefit.subscribeOn(Schedulers.io())) != null && (observableObserveOn2 = observableSubscribeOn2.observeOn(AndroidSchedulers.mainThread())) != null) {
                        C342540DOf.LIZ(observableObserveOn2, new Observer<AnchorBenefitResponse>() { // from class: X.0cl3
                            @Override // io.reactivex.Observer
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.Observer
                            public final void onComplete() {
                                ALog.i("product_entrance_show", "onComplete");
                            }

                            @Override // io.reactivex.Observer
                            public final void onError(Throwable error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                ALog.e("product_entrance_show", error.toString());
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(AnchorBenefitResponse anchorBenefitResponse) {
                                final String tip;
                                ECUrlModel icon;
                                String resultType;
                                String benefitType;
                                final AnchorBenefitResponse resp = anchorBenefitResponse;
                                Intrinsics.checkNotNullParameter(resp, "resp");
                                String awmeId = str;
                                Intrinsics.checkNotNullParameter(awmeId, "awmeId");
                                HashSet<String> hashSet = C1028360cl5.LIZ;
                                if (!hashSet.contains(awmeId)) {
                                    String awmeId2 = str;
                                    Intrinsics.checkNotNullParameter(awmeId2, "awmeId");
                                    if (hashSet.size() >= 10000) {
                                        hashSet.clear();
                                    }
                                    hashSet.add(awmeId2);
                                    AnchorBenefitToast toast = resp.getToast();
                                    Map<String, String> trackParams = null;
                                    if (toast != null && (tip = toast.getTip()) != null && tip.length() != 0) {
                                        AnchorBenefitToast toast2 = resp.getToast();
                                        if (toast2 != null) {
                                            icon = toast2.getIcon();
                                        } else {
                                            icon = null;
                                        }
                                        AnchorBenefitToast toast3 = resp.getToast();
                                        if (toast3 != null) {
                                            resultType = toast3.getResultType();
                                        } else {
                                            resultType = null;
                                        }
                                        final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                        if (icon == null) {
                                            AnchorBenefitToast toast4 = resp.getToast();
                                            if (toast4 != null) {
                                                benefitType = toast4.getBenefitType();
                                            } else {
                                                benefitType = null;
                                            }
                                            AnchorBenefitToast toast5 = resp.getToast();
                                            if (toast5 != null) {
                                                trackParams = toast5.getTrackParams();
                                            }
                                            this.LJIIIIZZ(applicationContext, tip, null, str3, str2, str, str4, str6, resultType, str5, trackParams, benefitType);
                                            return;
                                        }
                                        IECImageService iECImageService = (IECImageService) ServiceManager.get().getService(IECImageService.class);
                                        final ShopAnchorService shopAnchorService = this;
                                        final String str14 = str3;
                                        final String str15 = str2;
                                        final String str16 = str;
                                        final String str17 = str4;
                                        final String str18 = str6;
                                        final String str19 = str5;
                                        final String str20 = resultType;
                                        iECImageService.fetchImageByUrl(icon, new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.ShopAnchorService$getVideoAnchorRedPacketUseNewApi$1$1$onNext$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                                                String benefitType2;
                                                String benefitType3;
                                                Bitmap bitmap2 = bitmap;
                                                Map<String, String> trackParams2 = null;
                                                if (bitmap2 != null) {
                                                    try {
                                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap2, DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(16), true);
                                                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(applicationContext.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                                                        AnchorBenefitToast toast6 = resp.getToast();
                                                        if (toast6 != null) {
                                                            benefitType3 = toast6.getBenefitType();
                                                        } else {
                                                            benefitType3 = null;
                                                        }
                                                        AnchorBenefitToast toast7 = resp.getToast();
                                                        if (toast7 != null) {
                                                            trackParams2 = toast7.getTrackParams();
                                                        }
                                                        shopAnchorService.LJIIIIZZ(applicationContext, tip, bitmapDrawable, str14, str15, str16, str17, str18, str20, str19, trackParams2, benefitType3);
                                                    } catch (Exception e) {
                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.ShopAnchorService$getVideoAnchorRedPacketUseNewApi$1$1$onNext$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                                        EnsureManager.ensureNotReachHere(e);
                                                    }
                                                } else {
                                                    AnchorBenefitToast toast8 = resp.getToast();
                                                    if (toast8 != null) {
                                                        benefitType2 = toast8.getBenefitType();
                                                    } else {
                                                        benefitType2 = null;
                                                    }
                                                    AnchorBenefitToast toast9 = resp.getToast();
                                                    if (toast9 != null) {
                                                        trackParams2 = toast9.getTrackParams();
                                                    }
                                                    shopAnchorService.LJIIIIZZ(applicationContext, tip, null, str14, str15, str16, str17, str18, str20, str19, trackParams2, benefitType2);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        });
                                        return;
                                    }
                                    ALog.e("product_entrance_show", "Tip is null or empty.");
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            if (!C1027230cjG.LIZ() || str == null || str.length() == 0 || str6 == null || str6.length() == 0 || !LIZ.contains(str6)) {
                return;
            }
            IAnchorRedPacketApi.LIZ.getClass();
            IAnchorRedPacketApi iAnchorRedPacketApi2 = C1027310cjO.LIZIZ;
            if (iAnchorRedPacketApi2 == null) {
                return;
            }
            if (str2 == null) {
                str8 = "";
            } else {
                str8 = str2;
            }
            if (str3 == null) {
                str9 = "";
            } else {
                str9 = str3;
            }
            if (str4 == null) {
                str10 = "";
            } else {
                str10 = str4;
            }
            if (str7 != null) {
                str13 = str7;
            }
            Observable<ApplyAnchorRedPacketResponse> videoAnchorRedPacket = iAnchorRedPacketApi2.getVideoAnchorRedPacket(str, str8, str9, str10, str6, str13);
            if (videoAnchorRedPacket == null || (observableSubscribeOn = videoAnchorRedPacket.subscribeOn(Schedulers.io())) == null || (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null) {
                return;
            }
            observableObserveOn.subscribe(new Observer<ApplyAnchorRedPacketResponse>() { // from class: X.0cl2
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable disposable) {
                    Intrinsics.checkNotNullParameter(disposable, "disposable");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    ALog.i("product_entrance_show", "onComplete");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    ALog.e("product_entrance_show", error.toString());
                }

                @Override // io.reactivex.Observer
                public final void onNext(ApplyAnchorRedPacketResponse applyAnchorRedPacketResponse) {
                    final String strLIZJ;
                    String strLIZ;
                    ULong uLongM2034boximpl;
                    ULong uLongM2034boximpl2;
                    ECUrlModel eCUrlModelLIZ;
                    C1028350cl4 c1028350cl4LIZIZ;
                    C1028350cl4 c1028350cl4LIZIZ2;
                    C1028350cl4 c1028350cl4LIZIZ3;
                    String strLIZ2;
                    ULong uLongM2034boximpl3;
                    ULong uLongM2034boximpl4;
                    ECUrlModel eCUrlModelLIZ2;
                    C1028350cl4 c1028350cl4LIZIZ4;
                    C1028350cl4 c1028350cl4LIZIZ5;
                    C1028350cl4 c1028350cl4LIZIZ6;
                    ApplyAnchorRedPacketResponse resp = applyAnchorRedPacketResponse;
                    Intrinsics.checkNotNullParameter(resp, "resp");
                    String awmeId = str;
                    Intrinsics.checkNotNullParameter(awmeId, "awmeId");
                    HashSet<String> hashSet = C1028360cl5.LIZ;
                    String strLIZJ2 = null;
                    if (hashSet.contains(awmeId)) {
                        C346540DbV banner = resp.getBanner();
                        if (banner != null) {
                            strLIZ2 = banner.LIZ();
                        } else {
                            strLIZ2 = null;
                        }
                        C346540DbV banner2 = resp.getBanner();
                        if (banner2 != null) {
                            uLongM2034boximpl3 = ULong.m2034boximpl(banner2.LIZJ());
                        } else {
                            uLongM2034boximpl3 = null;
                        }
                        C346540DbV banner3 = resp.getBanner();
                        if (banner3 != null) {
                            uLongM2034boximpl4 = ULong.m2034boximpl(banner3.LIZLLL());
                        } else {
                            uLongM2034boximpl4 = null;
                        }
                        C346540DbV banner4 = resp.getBanner();
                        if (banner4 != null && (c1028350cl4LIZIZ6 = banner4.LIZIZ()) != null) {
                            eCUrlModelLIZ2 = c1028350cl4LIZIZ6.LIZ();
                        } else {
                            eCUrlModelLIZ2 = null;
                        }
                        C346540DbV banner5 = resp.getBanner();
                        if (banner5 != null && (c1028350cl4LIZIZ5 = banner5.LIZIZ()) != null) {
                            strLIZJ2 = c1028350cl4LIZIZ5.LIZJ();
                        }
                        C346540DbV banner6 = resp.getBanner();
                        if (banner6 != null && (c1028350cl4LIZIZ4 = banner6.LIZIZ()) != null) {
                            c1028350cl4LIZIZ4.LIZIZ();
                        }
                        String str14 = str;
                        C341760DLf.LIZ = strLIZ2;
                        C341760DLf.LIZIZ = uLongM2034boximpl3;
                        C341760DLf.LIZJ = uLongM2034boximpl4;
                        C341760DLf.LIZLLL = eCUrlModelLIZ2;
                        C341760DLf.LJ = strLIZJ2;
                        C341760DLf.LJFF = str14;
                        return;
                    }
                    String awmeId2 = str;
                    Intrinsics.checkNotNullParameter(awmeId2, "awmeId");
                    if (hashSet.size() >= 10000) {
                        hashSet.clear();
                    }
                    hashSet.add(awmeId2);
                    C1028350cl4 feedItemAnchors = resp.getFeedItemAnchors();
                    if (feedItemAnchors != null && (strLIZJ = feedItemAnchors.LIZJ()) != null && strLIZJ.length() != 0) {
                        ECUrlModel eCUrlModelLIZ3 = resp.getFeedItemAnchors().LIZ();
                        final String strLIZIZ = resp.getFeedItemAnchors().LIZIZ();
                        final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        if (eCUrlModelLIZ3 == null) {
                            this.LJIIIIZZ(applicationContext, strLIZJ, null, str3, str2, str, str4, str6, strLIZIZ, str5, null, null);
                            return;
                        }
                        IECImageService iECImageService = (IECImageService) ServiceManager.get().getService(IECImageService.class);
                        final ShopAnchorService shopAnchorService = this;
                        final String str15 = str3;
                        final String str16 = str2;
                        final String str17 = str;
                        final String str18 = str4;
                        final String str19 = str6;
                        final String str20 = str5;
                        iECImageService.fetchImageByUrl(eCUrlModelLIZ3, new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.ShopAnchorService$getVideoAnchorRedPacket$1$onNext$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                                Bitmap bitmap2 = bitmap;
                                if (bitmap2 != null) {
                                    try {
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap2, DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(16), true);
                                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                                        shopAnchorService.LJIIIIZZ(applicationContext, strLIZJ, new BitmapDrawable(applicationContext.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap), str15, str16, str17, str18, str19, strLIZIZ, str20, null, null);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.ShopAnchorService$getVideoAnchorRedPacket$1$onNext$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                        EnsureManager.ensureNotReachHere(e);
                                    }
                                } else {
                                    shopAnchorService.LJIIIIZZ(applicationContext, strLIZJ, null, str15, str16, str17, str18, str19, strLIZIZ, str20, null, null);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        C346540DbV banner7 = resp.getBanner();
                        if (banner7 != null) {
                            strLIZ = banner7.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        C346540DbV banner8 = resp.getBanner();
                        if (banner8 != null) {
                            uLongM2034boximpl = ULong.m2034boximpl(banner8.LIZJ());
                        } else {
                            uLongM2034boximpl = null;
                        }
                        C346540DbV banner9 = resp.getBanner();
                        if (banner9 != null) {
                            uLongM2034boximpl2 = ULong.m2034boximpl(banner9.LIZLLL());
                        } else {
                            uLongM2034boximpl2 = null;
                        }
                        C346540DbV banner10 = resp.getBanner();
                        if (banner10 != null && (c1028350cl4LIZIZ3 = banner10.LIZIZ()) != null) {
                            eCUrlModelLIZ = c1028350cl4LIZIZ3.LIZ();
                        } else {
                            eCUrlModelLIZ = null;
                        }
                        C346540DbV banner11 = resp.getBanner();
                        if (banner11 != null && (c1028350cl4LIZIZ2 = banner11.LIZIZ()) != null) {
                            strLIZJ2 = c1028350cl4LIZIZ2.LIZJ();
                        }
                        C346540DbV banner12 = resp.getBanner();
                        if (banner12 != null && (c1028350cl4LIZIZ = banner12.LIZIZ()) != null) {
                            c1028350cl4LIZIZ.LIZIZ();
                        }
                        String str21 = str;
                        C341760DLf.LIZ = strLIZ;
                        C341760DLf.LIZIZ = uLongM2034boximpl;
                        C341760DLf.LIZJ = uLongM2034boximpl2;
                        C341760DLf.LIZLLL = eCUrlModelLIZ;
                        C341760DLf.LJ = strLIZJ2;
                        C341760DLf.LJFF = str21;
                        return;
                    }
                    ALog.e("product_entrance_show", "Tip is null or empty.");
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x035b  */
    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.content.Context r20, com.ss.android.ugc.aweme.feed.model.Aweme r21, com.ss.android.ugc.aweme.commerce.model.SimplePromotion r22, org.json.JSONObject r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.util.Map<java.lang.String, java.lang.String> r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.ShopAnchorService.LIZJ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.commerce.model.SimplePromotion, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map):void");
    }

    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public void onAnchorToastShowEvent(Context context, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final Map<String, String> map, final String str9) {
        Intrinsics.checkNotNullParameter(context, "context");
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.1FBH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1FBG c1fbg = new C1FBG();
                String str10 = str;
                String str11 = str2;
                String str12 = str3;
                String str13 = str4;
                String str14 = str5;
                String str15 = str6;
                String str16 = str7;
                String str17 = str8;
                String str18 = str9;
                Map<String, String> map2 = map;
                c1fbg.LJ = str10;
                c1fbg.LJFF = str11;
                c1fbg.LJI = str12;
                c1fbg.LJII = str13;
                c1fbg.LJIIIIZZ = str14;
                c1fbg.LJIIIZ = str15;
                c1fbg.LJIIJ = str16;
                c1fbg.LJIIJJI = str17;
                c1fbg.LJIIL = str18;
                if (map2 != null) {
                    c1fbg.LIZ(map2);
                }
                c1fbg.LJI();
            }
        });
    }

    public final void LJIIIIZZ(Context context, String str, BitmapDrawable bitmapDrawable, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map, String str9) {
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS133S1200000_1(context, str, bitmapDrawable, 4));
        onAnchorToastShowEvent(context, str2, str4, str3, str5, str6, str, str7, str8, map, str9);
    }
}
