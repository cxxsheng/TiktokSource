package com.ss.android.ugc.aweme.sticker;

import X.C1339490kqu;
import X.C1968507ge;
import X.C418520GMl;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.widget.InteractStickerWidget;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class InteractStickerServiceImpl implements IInteractStickerService {
    public static volatile InteractStickerServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(503));

    public static InteractStickerServiceImpl LJIIIIZZ() {
        if (LIZIZ == null) {
            synchronized (InteractStickerServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new InteractStickerServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.IInteractStickerService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.IInteractStickerService
    public final InteractStickerWidget LIZLLL() {
        ToolsLogUtil.e(C418520GMl.LIZIZ, "[InteractStickerServiceImpl#getInteractStickerWidget]");
        return new InteractStickerWidget();
    }

    public static IInteractStickerService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInteractStickerService.class, false);
        if (serviceFromMap != null) {
            return (IInteractStickerService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IInteractStickerService
    public final void LIZJ(long j, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        EventBusWrapper.post(new C1968507ge(aid, j));
    }

    @Override // com.ss.android.ugc.aweme.sticker.IInteractStickerService
    public final void LJ(Context context, String str, InteractStickerParams interactStickerParams) {
        String str2;
        String str3;
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        Long lValueOf = null;
        if (interactStickerParams != null) {
            str2 = interactStickerParams.LJI;
            str3 = interactStickerParams.LJII;
            lValueOf = Long.valueOf(interactStickerParams.LJIIIIZZ);
        } else {
            str2 = null;
            str3 = null;
        }
        String cid = String.valueOf(lValueOf);
        if (interactStickerParams != null) {
            j = interactStickerParams.LJIIIZ;
        } else {
            j = 0;
        }
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (str2 != null && str2.length() != 0) {
            JSONObject jSONObjectLIZ = C1339490kqu.LIZ(context, str2);
            C1339490kqu.LIZJ(str, jSONObjectLIZ);
            C1339490kqu.LIZLLL(context, "poi_sticker_jump", str3, cid, j, jSONObjectLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IInteractStickerService
    public final void LJI(Context context, String str, InteractStickerParams interactStickerParams) {
        String str2;
        String str3;
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        Long lValueOf = null;
        if (interactStickerParams != null) {
            str2 = interactStickerParams.LJI;
            str3 = interactStickerParams.LJII;
            lValueOf = Long.valueOf(interactStickerParams.LJIIIIZZ);
        } else {
            str2 = null;
            str3 = null;
        }
        String cid = String.valueOf(lValueOf);
        if (interactStickerParams != null) {
            j = interactStickerParams.LJIIIZ;
        } else {
            j = 0;
        }
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (str2 != null && str2.length() != 0) {
            JSONObject jSONObjectLIZ = C1339490kqu.LIZ(context, str2);
            C1339490kqu.LIZJ(str, jSONObjectLIZ);
            C1339490kqu.LIZLLL(context, "poi_sticker_click", str3, cid, j, jSONObjectLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IInteractStickerService
    public final void LIZIZ(Context context, String area, InteractStickerParams interactStickerParams) throws JSONException {
        String str;
        String str2;
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(area, "area");
        Long lValueOf = null;
        if (interactStickerParams != null) {
            str = interactStickerParams.LJI;
            str2 = interactStickerParams.LJII;
            lValueOf = Long.valueOf(interactStickerParams.LJIIIIZZ);
        } else {
            str = null;
            str2 = null;
        }
        String cid = String.valueOf(lValueOf);
        if (interactStickerParams != null) {
            j = interactStickerParams.LJIIIZ;
        } else {
            j = 0;
        }
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ad vote click event : ");
            sb.append(area);
            StringBuilderCache.release(sb);
            JSONObject jSONObjectLIZ = C1339490kqu.LIZ(context, str);
            JSONObject jSONObject = (JSONObject) jSONObjectLIZ.opt("ad_extra_data");
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("poll_click_area", area);
                jSONObjectLIZ.put("ad_extra_data", jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.int36", "gvotclext1j", "org/json/JSONException", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
            C1339490kqu.LIZLLL(context, "poll_sticker_click", str2, cid, j, jSONObjectLIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    @Override // com.ss.android.ugc.aweme.sticker.IInteractStickerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(long r15, java.lang.String r17, kotlin.coroutines.Continuation r18) {
        /*
            r14 = this;
            r12 = 0
            r3 = r18
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl$getFlashMobDetailData$1
            if (r0 == 0) goto L89
            r6 = r3
            com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl$getFlashMobDetailData$1 r6 = (com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl$getFlashMobDetailData$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L89
            int r2 = r2 - r1
            r6.label = r2
        L15:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L4c
            if (r0 != r4) goto L8f
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailResponse r1 = (com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailResponse) r1
            r1.combineAwemeListAndFlashMobList()
            java.util.List r0 = r1.getAwemeList()
            if (r0 == 0) goto L4a
            java.util.List r4 = kotlin.collections.CollectionsKt.filterNotNull(r0)
        L34:
            kotlin.Triple r3 = new kotlin.Triple
            boolean r0 = r1.getHasMore()
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            long r0 = r1.getCursor()
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r3.<init>(r4, r2, r0)
            return r3
        L4a:
            r4 = 0
            goto L34
        L4c:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = com.ss.android.ugc.aweme.setting.FlashMobDefaultFullScreenPage.enable()
            r3 = 31744(0x7c00, float:4.4483E-41)
            if (r0 == 0) goto L7c
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 12
            java.lang.String r0 = "flash_mob_panel_load_count_full_page"
            int r11 = r2.getIntValue(r4, r0, r3, r1)
        L63:
            kotlin.Lazy r0 = r14.LIZ
            java.lang.Object r7 = r0.getValue()
            com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailApi r7 = (com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailApi) r7
            r8 = r17
            r9 = r15
            r13 = r12
            kotlinx.coroutines.Deferred r0 = r7.getFlashMobDetailData(r8, r9, r11, r12, r13)
            r6.label = r4
            java.lang.Object r1 = r0.await(r6)
            if (r1 != r5) goto L25
            return r5
        L7c:
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 9
            java.lang.String r0 = "flash_mob_panel_load_count"
            int r11 = r2.getIntValue(r4, r0, r3, r1)
            goto L63
        L89:
            com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl$getFlashMobDetailData$1 r6 = new com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl$getFlashMobDetailData$1
            r6.<init>(r14, r3)
            goto L15
        L8f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl.LJFF(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
