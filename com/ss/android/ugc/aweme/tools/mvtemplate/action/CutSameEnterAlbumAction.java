package com.ss.android.ugc.aweme.tools.mvtemplate.action;

import X.AbstractBinderC757100Tg9;
import X.AbstractC422060Ga1;
import X.BinderC756990Tfy;
import X.C1113830eyw;
import X.C1G59;
import X.C432830GrO;
import X.C433190Gry;
import X.C765500Tth;
import X.InterfaceC1113840eyx;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mv.CutSameMobForOffline;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.CutPlayerActivityLv;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameReporter;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameThemeUtils;
import com.ss.android.ugc.aweme.videoquality.processor2.SourceStageTemplateSceneCutsameMinSizeProcessor;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.CutSourceType;
import com.ss.android.ugc.cut_ui.player.CutSameVideoConfig;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CutSameEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final NewMvItem LIZIZ;
    public final ShortVideoContext LIZJ;
    public final Bundle LIZLLL;
    public final AbstractBinderC757100Tg9 LJ;
    public final Function1<Boolean, Unit> LJFF;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        String shootWay;
        CutsameDataItem cutsameDataItem;
        ShortVideoContext shortVideoContext;
        EditReportModel editReportModel;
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
            C432830GrO.LJFF = false;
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
                sb.append(", templateUrl=");
                sb.append(cutsameDataItem.getTemplateUrl());
                C1G59.LJIILJJIL(c433190Gry, "CutSame", StringBuilderCache.release(sb));
                if (!cutsameDataItem.isValid() && (shortVideoContext = this.LIZJ) != null && !shortVideoContext.LJJIIZ()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112c1b, C765500Tth.LIZIZ());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start cut same error data not valid:");
                    sb2.append(cutsameDataItem.getTemplateUrl());
                    sb2.append(',');
                    sb2.append(cutsameDataItem.getExtra());
                    sb2.append(',');
                    sb2.append(cutsameDataItem.getMd5());
                    C1G59.LJI(c433190Gry, StringBuilderCache.release(sb2));
                    Function1<Boolean, Unit> function1 = this.LJFF;
                    if (function1 != null) {
                        function1.invoke(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(652);
                Intrinsics.checkNotNullParameter(aFLambdaS348S0000000_50, "<set-?>");
                EffectManagerSingleton.LIZIZ = aFLambdaS348S0000000_50;
                C1113830eyw.LIZ = new InterfaceC1113840eyx() { // from class: X.0Rzq
                    @Override // X.InterfaceC1113840eyx
                    public final void LIZ(String tag, String msg) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(tag);
                        sb3.append('|');
                        sb3.append(msg);
                        C1G59.LIZJ(c433190Gry2, StringBuilderCache.release(sb3));
                    }

                    @Override // X.InterfaceC1113840eyx
                    public final void LIZJ(String tag, String msg) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(tag);
                        sb3.append('|');
                        sb3.append(msg);
                        C1G59.LJI(c433190Gry2, StringBuilderCache.release(sb3));
                    }

                    @Override // X.InterfaceC1113840eyx
                    public final void LIZLLL(String tag, String msg) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(tag);
                        sb3.append('|');
                        sb3.append(msg);
                        C1G59.LJIJ(c433190Gry2, StringBuilderCache.release(sb3));
                    }

                    @Override // X.InterfaceC1113840eyx
                    public final void LJ(String tag, String msg) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(tag);
                        sb3.append('|');
                        sb3.append(msg);
                        C1G59.LJIILIIL(c433190Gry2, StringBuilderCache.release(sb3));
                    }

                    @Override // X.InterfaceC1113840eyx
                    public final void LIZIZ(String tag, String msg, Throwable t2) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(tag);
                        sb3.append('|');
                        sb3.append(msg);
                        C1G59.LJI(c433190Gry2, StringBuilderCache.release(sb3));
                    }
                };
                CutSameThemeUtils.LIZ.getClass();
                CutSameThemeUtils.LIZLLL();
                String templateUrl = cutsameDataItem.getTemplateUrl();
                Intent intent = new Intent(this.LIZ, (Class<?>) CutPlayerActivityLv.class);
                intent.putExtra("new_mv_item", this.LIZIZ);
                intent.putExtra("arg_cut_source", new CutSource(templateUrl, CutSourceType.URL));
                intent.putExtra("template_type", "LV");
                new CutSameReporter().LIZ(intent);
                AbstractBinderC757100Tg9 abstractBinderC757100Tg9 = this.LJ;
                if (abstractBinderC757100Tg9 != null) {
                    abstractBinderC757100Tg9.LIZIZ(intent);
                }
                intent.putExtras(this.LIZLLL);
                intent.putExtra("extra_opt", cutsameDataItem.getExtra());
                intent.putExtra("zip_md5", cutsameDataItem.getMd5());
                intent.putExtra("key_short_video_context", this.LIZJ);
                intent.putExtra("key_choose_scene", 5);
                intent.putExtra("key_album_support_live_photo", false);
                intent.putExtra("key_album_add_live_photo_tab", false);
                intent.putExtra("material_source", "mv_entrance");
                intent.putExtra("Key_mv_id", String.valueOf(this.LIZIZ.getId()));
                String lokiId = this.LIZIZ.getLokiId();
                if (lokiId != null) {
                    intent.putExtra("Key_mv_loki_id", lokiId);
                }
                CutSameVideoConfig cutSameVideoConfigLIZ = new SourceStageTemplateSceneCutsameMinSizeProcessor().LIZ();
                if (cutSameVideoConfigLIZ != null) {
                    intent.putExtra("cut_same_video_config", cutSameVideoConfigLIZ);
                }
                intent.putExtra("mv_type", this.LIZIZ.getType());
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this.LIZ, intent, 10111);
                Function1<Boolean, Unit> function12 = this.LJFF;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
                CutSameMobForOffline.LIZ(new ALambdaS840S0100000_9(this, 495));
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

    public CutSameEnterAlbumAction(Activity activity, NewMvItem newMvItem, ShortVideoContext shortVideoContext, Bundle bundle, BinderC756990Tfy binderC756990Tfy, Function1 function1) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = activity;
        this.LIZIZ = newMvItem;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = bundle;
        this.LJ = binderC756990Tfy;
        this.LJFF = function1;
    }
}
