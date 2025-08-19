package com.ss.android.ugc.aweme.inspire.detail;

import X.C0GHO;
import X.C421070GWg;
import X.C424330Gdg;
import X.C424420Gdp;
import android.app.Activity;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.property.AIPortraitDisplayAdjust;
import com.ss.android.ugc.aweme.setting.InspireTabDetailPageSupportMaterialShare;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitSwitchAvatarView;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.ALambdaS79S1300000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes2.dex */
public final class RecordInspireDetailTopUIPresenter extends DetailFeedQPresenter<RecordInspireDetailFeedParam> {
    public final Lazy a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Object value = this.a.getValue();
        value.getClass();
        EventBus.getDefault().unregister(value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordInspireDetailTopUIPresenter(IDetailFeedContext<RecordInspireDetailFeedParam> context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(311));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        super.onFirstBind(qModel);
        C421070GWg c421070GWg = (C421070GWg) this.a.getValue();
        Query query = getQuery();
        c421070GWg.getClass();
        Intrinsics.checkNotNullParameter(query, "query");
        c421070GWg.LIZ = (LoraMultiPortraitSwitchAvatarView) query.find(R.id.znk).viewNullable();
        c421070GWg.LIZIZ = (ImageView) query.find(R.id.lz__res_0x7f0a50f2).viewNullable();
        EventBus.getDefault().register(c421070GWg);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FragmentActivity fragmentActivity;
        AiPortraitModelStruct aiPortraitModelStructLJ;
        TemplateResponseItem template;
        boolean z;
        AiPortraitUserModelStruct modelInfoImpl;
        String strLIZ;
        List<String> urlListImpl;
        String strLIZ2;
        ImageView imageView;
        TemplateResponseItem template2;
        super.onBind(qModel);
        String strValueOf = null;
        Long lValueOf = null;
        strValueOf = null;
        if ((qModel instanceof DetailAwemeQModel) && qModel != null) {
            int awemePosition = getFeedContext().feedDataContext().getAwemePosition(((DetailAwemeQModel) qModel).getAweme().getAid());
            List<TmpMaterialDetail> dataList = getFeedParam().getDataList();
            if (!dataList.isEmpty() && dataList.size() > awemePosition && awemePosition >= 0) {
                TmpMaterialDetail data = dataList.get(awemePosition);
                Activity activityP = getFeedContext().getActivityP();
                if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
                    C421070GWg c421070GWg = (C421070GWg) this.a.getValue();
                    AiPortraitModelListResponse loraUgcMultiPortraitListResp = getFeedParam().getLoraUgcMultiPortraitListResp();
                    c421070GWg.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    if (data.getType() == InspirationMaterialType.AigcEffect.getType() || ((template2 = data.getTemplate()) != null && C424330Gdg.LJ(template2))) {
                        if (loraUgcMultiPortraitListResp != null) {
                            aiPortraitModelStructLJ = C0GHO.LJ(loraUgcMultiPortraitListResp);
                        } else {
                            aiPortraitModelStructLJ = null;
                        }
                        NewFaceStickerBean effect = data.getEffect();
                        if ((effect != null && (strLIZ2 = C424330Gdg.LIZ(effect)) != null && EditReportModelKt.LJIIIIZZ(strLIZ2)) || ((template = data.getTemplate()) != null && C424330Gdg.LJ(template))) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (aiPortraitModelStructLJ != null && aiPortraitModelStructLJ.getTaskStatusImpl() != AiPortraitTaskStatusEnum.AiPortraitFailed.getValue() && z) {
                            LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView = c421070GWg.LIZ;
                            if (loraMultiPortraitSwitchAvatarView != null) {
                                loraMultiPortraitSwitchAvatarView.setVisibility(0);
                            }
                            LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView2 = c421070GWg.LIZ;
                            if (loraMultiPortraitSwitchAvatarView2 != null) {
                                loraMultiPortraitSwitchAvatarView2.setClickToSwitchPanel(true);
                            }
                            Integer numValueOf = Integer.valueOf(aiPortraitModelStructLJ.getTaskStatusImpl());
                            int value = AiPortraitTaskStatusEnum.AiPortraitFinished.getValue();
                            if (numValueOf != null && numValueOf.intValue() == value) {
                                LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView3 = c421070GWg.LIZ;
                                if (loraMultiPortraitSwitchAvatarView3 != null) {
                                    UrlStruct coverImpl = aiPortraitModelStructLJ.getCoverImpl();
                                    if (coverImpl != null) {
                                        urlListImpl = coverImpl.getUrlListImpl();
                                    } else {
                                        urlListImpl = null;
                                    }
                                    loraMultiPortraitSwitchAvatarView3.LIZ(urlListImpl);
                                }
                            } else {
                                LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView4 = c421070GWg.LIZ;
                                if (loraMultiPortraitSwitchAvatarView4 != null) {
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C0GHO.LIZLLL(Integer.valueOf(aiPortraitModelStructLJ.getModelUserTypeImpl())));
                                    lightenImageRequestBuilderLoad.callerId("MultiLoraPortraitSwitchAvatarView");
                                    lightenImageRequestBuilderLoad.into(loraMultiPortraitSwitchAvatarView4.a);
                                    lightenImageRequestBuilderLoad.display();
                                }
                            }
                            LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView5 = c421070GWg.LIZ;
                            if (loraMultiPortraitSwitchAvatarView5 != null) {
                                loraMultiPortraitSwitchAvatarView5.setPortraitResp(loraUgcMultiPortraitListResp);
                            }
                            NewFaceStickerBean effect2 = data.getEffect();
                            if (effect2 != null && (strLIZ = C424330Gdg.LIZ(effect2)) != null && EditReportModelKt.LJIIIIZZ(strLIZ)) {
                                LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView6 = c421070GWg.LIZ;
                                if (loraMultiPortraitSwitchAvatarView6 != null) {
                                    loraMultiPortraitSwitchAvatarView6.setAIEntrance("effect_card_detail");
                                }
                                LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView7 = c421070GWg.LIZ;
                                if (loraMultiPortraitSwitchAvatarView7 != null) {
                                    loraMultiPortraitSwitchAvatarView7.setEnterFrom("aigc_create_page");
                                }
                                LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView8 = c421070GWg.LIZ;
                                if (loraMultiPortraitSwitchAvatarView8 != null) {
                                    loraMultiPortraitSwitchAvatarView8.setAigcType(C424330Gdg.LIZ(data.getEffect()));
                                }
                            }
                        } else if (((Boolean) AIPortraitDisplayAdjust.LIZ.getValue()).booleanValue() && loraUgcMultiPortraitListResp != null && (modelInfoImpl = loraUgcMultiPortraitListResp.getModelInfoImpl()) != null && Intrinsics.areEqual(modelInfoImpl.getHasCreatedModelImpl(), Boolean.TRUE) && z) {
                            LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView9 = c421070GWg.LIZ;
                            if (loraMultiPortraitSwitchAvatarView9 != null) {
                                loraMultiPortraitSwitchAvatarView9.setVisibility(0);
                            }
                            LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView10 = c421070GWg.LIZ;
                            if (loraMultiPortraitSwitchAvatarView10 != null) {
                                loraMultiPortraitSwitchAvatarView10.setClickToSwitchPanel(false);
                                ConcurrentHashMap<AICreationRemoteImageHelper.AICreationRemoteImageInfo, String> concurrentHashMap = AICreationRemoteImageHelper.LIZ;
                                LightenImageRequestBuilder lightenImageRequestBuilder = AICreationRemoteImageHelper.LIZ(AICreationRemoteImageHelper.AICreationRemoteImageInfo.AIGC_PORTRAIT_EMPTY);
                                Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "lightenImageRequestBuilder");
                                lightenImageRequestBuilder.callerId("MultiLoraPortraitSwitchAvatarView");
                                lightenImageRequestBuilder.into(loraMultiPortraitSwitchAvatarView10.a);
                                lightenImageRequestBuilder.display();
                                loraMultiPortraitSwitchAvatarView10.setPortraitResp(loraUgcMultiPortraitListResp);
                                loraMultiPortraitSwitchAvatarView10.setAIEntrance("effect_card_detail");
                                loraMultiPortraitSwitchAvatarView10.setEnterFrom("aigc_create_page");
                                String str = C424420Gdp.LIZ.LIZ;
                                if (str == null) {
                                    str = "";
                                }
                                loraMultiPortraitSwitchAvatarView10.setShootWay(str);
                            }
                        } else {
                            LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView11 = c421070GWg.LIZ;
                            if (loraMultiPortraitSwitchAvatarView11 != null) {
                                loraMultiPortraitSwitchAvatarView11.setVisibility(8);
                            }
                        }
                    }
                    if (InspireTabDetailPageSupportMaterialShare.INSTANCE.getValue() && (imageView = c421070GWg.LIZIZ) != null) {
                        if (C421070GWg.LIZIZ(data.getType())) {
                            C421070GWg.LIZ(imageView, new ALambdaS840S0100000_9(data, 64), new ALambdaS283S0300000_9(fragmentActivity, data, c421070GWg, 9));
                            return;
                        }
                        if (data.getType() != InspirationMaterialType.ImageTemplate.getType() && data.getType() != InspirationMaterialType.VideoTemplatePixel.getType()) {
                            TemplateResponseItem template3 = data.getTemplate();
                            if (template3 != null) {
                                lValueOf = Long.valueOf(template3.getId());
                            }
                            strValueOf = String.valueOf(lValueOf);
                        }
                        C421070GWg.LIZ(imageView, new ALambdaS840S0100000_9(data, 65), new ALambdaS79S1300000_9(fragmentActivity, data, strValueOf, c421070GWg, 1));
                    }
                }
            }
        }
    }
}
