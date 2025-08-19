package com.ss.android.ugc.aweme.commercialize.feed.photo.slide.horizon.holder;

import X.C1673740tY1;
import X.C1673830tYA;
import X.C19818112Zc;
import X.C929260aBF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagView;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.ugc.aweme.CustomTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagBean;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public /* synthetic */ class HorizonAdPhotosDetailVHPresenter$onBind$1 extends FunctionReferenceImpl implements Function2<TagBean, TagView, Unit> {
    public HorizonAdPhotosDetailVHPresenter$onBind$1(Object obj) {
        super(2, obj, HorizonAdPhotosDetailVHPresenter.class, "onTagViewShowSuccess", "onTagViewShowSuccess(Lcom/ss/ugc/aweme/TagBean;Lcom/ss/android/ugc/aweme/feed/quick/presenter/photos/TagView;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(TagBean tagBean, TagView tagView) {
        invoke2(tagBean, tagView);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(TagBean p0, TagView p1) {
        String str;
        CustomTagInteractionStickerStruct customTagInteractionStickerStruct;
        String str2;
        Object objCreateFailure;
        ICommonHorizonView commonHorizonView;
        C1673740tY1 c1673740tY1;
        C1673830tYA<C929260aBF> c1673830tYA;
        C929260aBF value;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        HorizonAdPhotosDetailVHPresenter horizonAdPhotosDetailVHPresenter = (HorizonAdPhotosDetailVHPresenter) this.receiver;
        if (!horizonAdPhotosDetailVHPresenter.LJIIJ() && (c1673740tY1 = (C1673740tY1) horizonAdPhotosDetailVHPresenter.f9190t.getValue()) != null && (c1673830tYA = c1673740tY1.j) != null && (value = c1673830tYA.getValue()) != null && !value.LIZ) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (horizonAdPhotosDetailVHPresenter.LJIIJ() && horizonAdPhotosDetailVHPresenter.k.LIZIZ().LJIILL == horizonAdPhotosDetailVHPresenter.h && ((commonHorizonView = horizonAdPhotosDetailVHPresenter.k.getCommonHorizonView()) == null || commonHorizonView.getLastSelectedViewHolder() == null)) {
            return;
        }
        if (horizonAdPhotosDetailVHPresenter.LJIIJ()) {
            str = "attention_ad";
        } else {
            str = "draw_ad";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TagInteractionStickerStruct tagInteractStruct = p0.getTagInteractStruct();
        if (tagInteractStruct != null && (customTagInteractionStickerStruct = tagInteractStruct.customTag) != null && (str2 = customTagInteractionStickerStruct.name) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt != null) {
                        linkedHashMap.put(next, objOpt);
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.pho.sli9.hor.hol.hor10", "otagvssu", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        float fFloatValue = p1.getResultPointPosition()[0].floatValue() - p0.getX();
        float fFloatValue2 = p1.getResultPointPosition()[1].floatValue() - p0.getY();
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = horizonAdPhotosDetailVHPresenter.k.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        }
        C19818112Zc c19818112ZcLIZIZ = iAdLogServiceLJI.LIZIZ(str, "info_show", awemeRawAdLIZIZ, null, Boolean.TRUE, null);
        c19818112ZcLIZIZ.LIZLLL("ad_bubble", "refer");
        c19818112ZcLIZIZ.LIZJ(Float.valueOf(p0.getX()), "given_coords_x");
        c19818112ZcLIZIZ.LIZJ(Float.valueOf(p0.getY()), "given_coords_y");
        c19818112ZcLIZIZ.LIZJ(Float.valueOf(fFloatValue), "offset_distance_x");
        c19818112ZcLIZIZ.LIZJ(Float.valueOf(fFloatValue2), "offset_distance_y");
        c19818112ZcLIZIZ.LIZJ(p1.getResultPointPosition()[0], "adaptive_coords_x");
        c19818112ZcLIZIZ.LIZJ(p1.getResultPointPosition()[1], "adaptive_coords_y");
        c19818112ZcLIZIZ.LIZ(linkedHashMap);
        c19818112ZcLIZIZ.LJIIIZ();
    }
}
