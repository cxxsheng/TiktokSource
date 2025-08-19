package com.ss.android.ugc.gamora.editor.effectsticker.utils;

import X.C1895730zK4;
import X.C432510Gqs;
import com.GlobalProxyLancet;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes2.dex */
public final class GenericTemplateMusicFetcher {
    public static final GenericTemplateMusicFetcher LIZ = new GenericTemplateMusicFetcher();
    public static final Map<String, AVMusic> LIZIZ = new LinkedHashMap();

    public static void LIZIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        if (!VolumeAdjustmentOpt.LIZ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GenericTemplateMusicFetcher$fetchRecommendMusicIfNeed$1(cKGenericTemplateModel, null), 2, null);
    }

    public static void LIZLLL(CKGenericTemplateModel cKGenericTemplateModel) {
        if (C1895730zK4.LIZIZ(cKGenericTemplateModel) == null) {
            AVMusic aVMusicLIZ = LIZ(cKGenericTemplateModel, null);
            Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
            WeakHashMap<CKGenericTemplateModel, AVMusic> weakHashMap = C1895730zK4.LIZ;
            synchronized (weakHashMap) {
                weakHashMap.put(cKGenericTemplateModel, aVMusicLIZ);
            }
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TemplateMusic mock music ");
            sb.append(cKGenericTemplateModel.getTitle());
            ToolsLogUtil.d(c432510Gqs, StringBuilderCache.release(sb));
        }
    }

    public static void LJ(CKGenericTemplateModel cKGenericTemplateModel) {
        Long lValueOf;
        if (cKGenericTemplateModel != null && GenericTemplateExtKt.LIZIZ(Integer.valueOf((int) cKGenericTemplateModel.getType()))) {
            LIZLLL(cKGenericTemplateModel);
            return;
        }
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateMusic mockTemplateMusicIfNeed not support:");
        if (cKGenericTemplateModel != null) {
            lValueOf = Long.valueOf(cKGenericTemplateModel.getType());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ToolsLogUtil.d(c432510Gqs, StringBuilderCache.release(sb));
    }

    public static AVMusic LIZ(CKGenericTemplateModel cKGenericTemplateModel, AVMusic aVMusic) {
        String url;
        HashMap<String, CKGenericTemplateCover> cover_map;
        CKGenericTemplateCover cKGenericTemplateCover;
        if (aVMusic == null) {
            aVMusic = new AVMusic();
            aVMusic.musicType = MusicBuzModel.MusicType.ONLINE.ordinal();
        }
        aVMusic.isTemplateMusic = true;
        UrlModel urlModel = new UrlModel();
        if (cKGenericTemplateModel == null || (cover_map = cKGenericTemplateModel.getCover_map()) == null || (cKGenericTemplateCover = cover_map.get("cover")) == null || (url = cKGenericTemplateCover.getUrl()) == null) {
            url = "";
        }
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(url));
        aVMusic.coverMedium = urlModel;
        aVMusic.musicName = "模板默认配乐";
        aVMusic.id = 0L;
        aVMusic.mid = "0";
        return aVMusic;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.utils.GenericTemplateMusicFetcher.LIZJ(com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
