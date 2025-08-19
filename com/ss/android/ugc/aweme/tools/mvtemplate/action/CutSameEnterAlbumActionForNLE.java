package com.ss.android.ugc.aweme.tools.mvtemplate.action;

import X.AbstractBinderC757100Tg9;
import X.AbstractC422060Ga1;
import X.BinderC756990Tfy;
import X.C01B7;
import X.C1113830eyw;
import X.C1G59;
import X.C432830GrO;
import X.C433190Gry;
import X.C704590Rde;
import X.C718360Rzr;
import X.C749510TLm;
import X.C757030Tg2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.cut_android.TemplateSDK;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mv.CutSameMobForOffline;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.TemplateDavinciHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.CutPlayerActivityNLE;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameReporter;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameThemeUtils;
import com.ss.android.ugc.aweme.tools.mvtemplate.utils.CutSameLogInit;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.CutSourceType;
import com.ss.android.ugc.cut_ui.player.CutSameVideoConfig;
import com.ss.ugc.android.davinciresource.DavinciResource;
import com.ss.ugc.android.davinciresource.jni.DAVLoggerListener;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CutSameEnterAlbumActionForNLE extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final NewMvItem LIZIZ;
    public final ShortVideoContext LIZJ;
    public final Bundle LIZLLL;
    public final AbstractBinderC757100Tg9 LJ;
    public final Function1<Boolean, Unit> LJFF;

    static {
        TemplateDavinciHelper.LIZ();
    }

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        String shootWay;
        CutsameDataItem cutsameDataItem;
        ShortVideoContext shortVideoContext;
        EditReportModel editReportModel;
        TemplateSDK templateSDK = TemplateSDK.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context context = appContextManager.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        TemplateSDK.LIZIZ = context.getApplicationContext();
        Activity activity = this.LIZ;
        if (activity != null && !activity.isFinishing()) {
            ShortVideoContext shortVideoContext2 = this.LIZJ;
            if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            if (Intrinsics.areEqual("jianying_mv_page", shootWay) || Intrinsics.areEqual("jianying_mv_reuse", shootWay) || Intrinsics.areEqual("reuse_mv", shootWay) || Intrinsics.areEqual("mv_reuse", shootWay) || Intrinsics.areEqual("mv_scan", shootWay) || Intrinsics.areEqual("mv_page", shootWay)) {
                CutSameThemeUtils cutSameThemeUtils = CutSameThemeUtils.LIZ;
                NewMvItem newMvItem = this.LIZIZ;
                cutSameThemeUtils.getClass();
                CutSameThemeUtils.LIZIZ = newMvItem;
                CutSameThemeUtils.LIZJ = this.LIZJ;
            }
            NewMvItem newMvItem2 = this.LIZIZ;
            if (newMvItem2 != null) {
                C432830GrO.LIZLLL = new WeakReference<>(newMvItem2);
            }
            C432830GrO.LJFF = true;
            ShortVideoContext shortVideoContext3 = this.LIZJ;
            if (shortVideoContext3 != null) {
                C432830GrO.LJ = new WeakReference<>(shortVideoContext3);
            }
            NewMvItem newMvItem3 = this.LIZIZ;
            if (newMvItem3 != null && (cutsameDataItem = newMvItem3.getCutsameDataItem()) != null) {
                C433190Gry c433190Gry = C433190Gry.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TemplateMessage: id=");
                sb.append(this.LIZIZ.getId());
                sb.append(", version=");
                sb.append(cutsameDataItem.getTemplateVersion());
                sb.append(", nleTemplateUrl=");
                sb.append(cutsameDataItem.getNleTemplateUrl());
                sb.append(", templateUrl=");
                sb.append(cutsameDataItem.getTemplateUrl());
                C1G59.LJIILJJIL(c433190Gry, "CutSame", StringBuilderCache.release(sb));
                String nleTemplateUrl = cutsameDataItem.getNleTemplateUrl();
                if (!cutsameDataItem.isValidForNLETemplate() && (shortVideoContext = this.LIZJ) != null && !shortVideoContext.LJJIIZ()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112c1b, appContextManager.getApplicationContext());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start cut same error data not valid:");
                    sb2.append(nleTemplateUrl);
                    sb2.append(',');
                    sb2.append(cutsameDataItem.getExtra());
                    sb2.append(',');
                    sb2.append(cutsameDataItem.getMd5());
                    C1G59.LJII(c433190Gry, "CutSame", StringBuilderCache.release(sb2));
                    CreativeMonitorExperiment.LJII("tools_template_invalid_monitor", new ALambdaS80S0110000_9(this, false, 40));
                    Function1<Boolean, Unit> function1 = this.LJFF;
                    if (function1 != null) {
                        function1.invoke(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                CreativeMonitorExperiment.LJII("tools_template_invalid_monitor", new ALambdaS80S0110000_9(this, true, 40));
                AlgorithmResourceManager.Companion companion = AlgorithmResourceManager.Companion;
                if (companion.isInitialized()) {
                    companion.getInstance().LIZ(new String[]{""}, MapsKt__MapsJVMKt.mapOf(new Pair("models", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tt_matting_video", "ge_seg_lv_script", "tt_pet_matting_for_jianying"}))), new IEffectPlatformBaseListener<Long>() { // from class: X.0Tga
                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onSuccess(Long l) {
                            l.longValue();
                            C1G59.LJIILJJIL(C433190Gry.LIZIZ, "CutSame", "preDownloadEffectModel fetchResourcesNeed success");
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onFail(Long l, ExceptionResult exception) {
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            C1G59.LJIILJJIL(C433190Gry.LIZIZ, "CutSame", "preDownloadEffectModel fetchResourcesNeed failed");
                        }
                    });
                }
                Lazy lazy = CutSameLogInit.LIZ;
                DavinciResource.INSTANCE.setLogger((DAVLoggerListener) CutSameLogInit.LIZ.getValue());
                C718360Rzr logListener = (C718360Rzr) CutSameLogInit.LIZIZ.getValue();
                Intrinsics.checkNotNullParameter(logListener, "logListener");
                C1113830eyw.LIZ = logListener;
                Intent intent = new Intent(this.LIZ, (Class<?>) CutPlayerActivityNLE.class);
                intent.putExtra("new_mv_item", this.LIZIZ);
                intent.putExtra("template_type", "NLE");
                intent.putExtra("arg_cut_source", new CutSource(nleTemplateUrl, CutSourceType.URL));
                new CutSameReporter().LIZ(intent);
                AbstractBinderC757100Tg9 abstractBinderC757100Tg9 = this.LJ;
                if (abstractBinderC757100Tg9 != null) {
                    abstractBinderC757100Tg9.LIZIZ(intent);
                }
                intent.putExtras(this.LIZLLL);
                intent.putExtra("extra_opt", cutsameDataItem.getExtra());
                intent.putExtra("zip_md5", cutsameDataItem.getNleTemplateMd5());
                intent.putExtra("key_short_video_context", this.LIZJ);
                intent.putExtra("key_choose_scene", 5);
                intent.putExtra("key_album_support_live_photo", false);
                intent.putExtra("key_album_add_live_photo_tab", false);
                intent.putExtra("Key_mv_id", String.valueOf(this.LIZIZ.getId()));
                String lokiId = this.LIZIZ.getLokiId();
                if (lokiId != null) {
                    intent.putExtra("Key_mv_loki_id", lokiId);
                }
                C749510TLm c749510TLmLIZ = C01B7.LIZ();
                if (C01B7.LIZ().LIZLLL() == 1) {
                    if (C757030Tg2.LIZ()) {
                        intent.putExtra("cut_same_video_config", new CutSameVideoConfig(1080, c749510TLmLIZ.LIZ(), C704590Rde.LIZ()));
                    } else {
                        intent.putExtra("cut_same_video_config", new CutSameVideoConfig(OpenOptimizeTakePhotoMaxW.OPTION_W, c749510TLmLIZ.LIZIZ(), C704590Rde.LIZ()));
                    }
                }
                intent.putExtra("mv_type", this.LIZIZ.getType());
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this.LIZ, intent, 10111);
                Function1<Boolean, Unit> function12 = this.LJFF;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
                CutSameMobForOffline.LIZ(new ALambdaS840S0100000_9(this, 496));
                return;
            }
            Function1<Boolean, Unit> function13 = this.LJFF;
            if (function13 != null) {
                function13.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        Function1<Boolean, Unit> function14 = this.LJFF;
        if (function14 != null) {
            function14.invoke(Boolean.FALSE);
        }
    }

    public CutSameEnterAlbumActionForNLE(Activity activity, NewMvItem newMvItem, ShortVideoContext shortVideoContext, Bundle bundle, BinderC756990Tfy binderC756990Tfy, Function1 function1) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = activity;
        this.LIZIZ = newMvItem;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = bundle;
        this.LJ = binderC756990Tfy;
        this.LJFF = function1;
    }
}
