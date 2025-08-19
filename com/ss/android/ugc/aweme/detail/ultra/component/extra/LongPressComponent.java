package com.ss.android.ugc.aweme.detail.ultra.component.extra;

import X.AbstractC21647719h2;
import X.C0LOB;
import X.C0UMS;
import X.C10W6;
import X.C1278390jGM;
import X.C1351460lAD;
import X.C1690690tzM;
import X.C16EO;
import X.C19512111Fk;
import X.C1972707hK;
import X.C2026907q4;
import X.C2128408Fj;
import X.C21629519e6;
import X.C549580LaD;
import X.C565630M0g;
import X.InterfaceC2166308Ty;
import X.InterfaceC551280Lcx;
import Y.ADListenerS713S0100000_29;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelCleanModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.feed.model.poi.LifeSpuCardStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS1008S0100000_22;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class LongPressComponent extends C0LOB implements InterfaceC551280Lcx {
    public final Lazy b = FeedDescExternalKt.LIZLLL(new ALambdaS860S0100000_29(this, 242));

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    public final DisLikeAwemeLayout LJIJJLI() {
        return (DisLikeAwemeLayout) this.b.getValue();
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        DisLikeAwemeLayout disLikeAwemeLayoutLJIJJLI;
        if (LJIJJLI() != null && (disLikeAwemeLayoutLJIJJLI = LJIJJLI()) != null) {
            disLikeAwemeLayoutLJIJJLI.setListener(new InterfaceC2166308Ty() { // from class: X.0lA5
                @Override // X.InterfaceC2166308Ty
                public final void LIZ() {
                    this.LIZ.LJIJJ(false);
                }
            });
        }
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        DisLikeAwemeLayout disLikeAwemeLayoutLJIJJLI = LJIJJLI();
        if (disLikeAwemeLayoutLJIJJLI == null || !disLikeAwemeLayoutLJIJJLI.p) {
            return false;
        }
        LJIJJ(false);
        return true;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    public final void LJIJJ(boolean z) {
        float alpha;
        if (LJIJJLI() == null) {
            return;
        }
        DisLikeAwemeLayout disLikeAwemeLayoutLJIJJLI = LJIJJLI();
        if (disLikeAwemeLayoutLJIJJLI != null) {
            disLikeAwemeLayoutLJIJJLI.LIZ();
        }
        DisLikeAwemeLayout disLikeAwemeLayoutLJIJJLI2 = LJIJJLI();
        if (disLikeAwemeLayoutLJIJJLI2 != null) {
            disLikeAwemeLayoutLJIJJLI2.setInDislikeMode(false);
        }
        if (!FeedPinchService.INSTANCE.isPinchStableView(LJIILL().getActivity(), C549580LaD.LIZ(LJIILL())) || z) {
            View view = LJIILL().kV().LJJIII().getView();
            View view2 = LJIILL().kV().LJJIII().getView();
            if (view2 != null) {
                alpha = view2.getAlpha();
            } else {
                alpha = 0.0f;
            }
            C2128408Fj.LIZ(alpha, 1.0f, view);
        }
        C1278390jGM.LIZJ("DislikeAwemeEvent", "DetailPageFragment post Event from exitFullScreenCleanMode");
        C1351460lAD c1351460lAD = new C1351460lAD(false, 2, 1, LJIILL().getActivity().hashCode());
        if (z && ((Number) LongPressPanelCleanModeExp.LIZ.getValue()).intValue() != 0) {
            c1351460lAD.LJII = true;
        }
        EventBusWrapper.post(c1351460lAD);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0104  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cleanViewWhenDislike(X.C1351460lAD r7) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ultra.component.extra.LongPressComponent.cleanViewWhenDislike(X.0lAD):void");
    }

    @Subscribe
    public final void onDislikeAwemeEvent(C1351460lAD event) {
        int i;
        String uid;
        String pinchContentType;
        String str;
        int iRoundToInt;
        LongPressPanelSubSceneEnum longPressPanelSubSceneEnum;
        boolean zBooleanValue;
        int i2;
        String str2;
        List<Long> productIdList;
        Object spuCardTag;
        Object productMode;
        Object cardType;
        String poiId;
        String sortId;
        String reqId;
        LifeSpuCardStruct lifeSpuCard;
        int length;
        float alpha;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LJ == LJIILL().getActivity().hashCode() && !C2026907q4.LIZIZ(LJIILL().Iw().LJIJJ())) {
            Aweme awemeLJIJJ = LJIILL().Iw().LJIJJ();
            if ((awemeLJIJJ == null || !awemeLJIJJ.isPaidLiveVideo()) && event.LIZIZ == 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DetailPageFragment event:enterFrom = ");
                sb.append(event.LIZIZ);
                sb.append(" isEnter = ");
                sb.append(event.LIZ);
                sb.append(" type = ");
                sb.append(event.LJFF);
                C1278390jGM.LIZJ("DislikeAwemeEvent", StringBuilderCache.release(sb));
                boolean z = event.LIZ;
                if (z) {
                    i = event.LJFF;
                } else {
                    i = -1;
                }
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                FragmentActivity activity = LJIILL().getActivity();
                c565630M0g.getClass();
                C565630M0g.LIZ(activity).Ol1("DetailPageFragment#onDislikeAwemeEvent", !z);
                if (!z) {
                    int i3 = event.LJFF;
                    if (i3 == 5 || i3 == 9 || i3 == 6 || i3 == 7 || i3 == 8) {
                        LJIJJ(false);
                        return;
                    }
                    return;
                }
                if (!event.LJII) {
                    View view = LJIILL().kV().LJJIII().getView();
                    View view2 = LJIILL().kV().LJJIII().getView();
                    if (view2 != null) {
                        alpha = view2.getAlpha();
                    } else {
                        alpha = 0.0f;
                    }
                    C2128408Fj.LIZ(alpha, 0.0f, view);
                }
                float f = event.LIZJ;
                float f2 = event.LIZLLL;
                String str3 = event.LJIIJ;
                Intrinsics.checkNotNullExpressionValue(str3, "setEnterMethod(...)");
                if (LJIJJLI() != null) {
                    if (i != 0 && i != 3) {
                        return;
                    }
                    Aweme awemeLJIJJ2 = event.LJIIJJI;
                    if (awemeLJIJJ2 == null && (awemeLJIJJ2 = LJIILL().Iw().LJIJJ()) == null) {
                        return;
                    }
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("group_id", awemeLJIJJ2.getAid());
                    String str4 = "";
                    if (awemeLJIJJ2.getAuthor() == null) {
                        uid = "";
                    } else {
                        User author = awemeLJIJJ2.getAuthor();
                        Intrinsics.checkNotNull(author);
                        uid = author.getUid();
                    }
                    eventMapBuilder.appendParam("author_id", uid);
                    eventMapBuilder.appendParam("content_type", C16EO.LJIIIIZZ(awemeLJIJJ2));
                    eventMapBuilder.appendParam("aweme_type", awemeLJIJJ2.getAwemeType());
                    eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(awemeLJIJJ2)));
                    eventMapBuilder.appendParam("enter_from", C549580LaD.LIZ(LJIILL()));
                    eventMapBuilder.appendParam("long_press_x", Float.valueOf(f / ScreenUtils.getScreenWidth(LJIILL().getActivity())));
                    eventMapBuilder.appendParam("long_press_y", Float.valueOf(f2 / ScreenUtils.getScreenHeight(LJIILL().getActivity())));
                    C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                    User userLIZJ = C10W6.LIZJ();
                    Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
                    eventMapBuilder.appendParam("is_prop_creator_self", c19512111Fk.isEffectArtist(userLIZJ) ? 1 : 0);
                    eventMapBuilder.appendParam("enter_method", "detail");
                    if (awemeLJIJJ2.isLifeSpuCard()) {
                        pinchContentType = "product_card";
                    } else {
                        pinchContentType = FeedPinchService.INSTANCE.getPinchContentType(awemeLJIJJ2);
                    }
                    eventMapBuilder.appendParam("content_type", pinchContentType);
                    eventMapBuilder.appendParam("pinch_zoom", FeedPinchService.INSTANCE.isFromPinchStableView(LJIILL().getActivity(), C549580LaD.LIZ(LJIILL()), awemeLJIJJ2));
                    eventMapBuilder.appendParam("trigger_duration", C0UMS.LIZ());
                    String str5 = "0";
                    if (!awemeLJIJJ2.isStory()) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    eventMapBuilder.appendParam("is_story", str);
                    if (C21629519e6.LJJL(awemeLJIJJ2)) {
                        str5 = ProfileManager.VERSION;
                    }
                    eventMapBuilder.appendParam("is_new_story", str5);
                    eventMapBuilder.appendParam("category_da", awemeLJIJJ2.categoryDa);
                    if (C21629519e6.LJJJIL(awemeLJIJJ2)) {
                        List<ImageUrlStruct> list = awemeLJIJJ2.images;
                        Intrinsics.checkNotNull(list);
                        eventMapBuilder.appendParam("pic_cnt", list.size());
                        if (TextUtils.isEmpty(awemeLJIJJ2.getDesc())) {
                            length = 0;
                        } else {
                            String desc = awemeLJIJJ2.getDesc();
                            Intrinsics.checkNotNull(desc);
                            length = desc.length();
                        }
                        eventMapBuilder.appendParam("text_length", length);
                    }
                    if (awemeLJIJJ2.isLifeSpuCard()) {
                        if (awemeLJIJJ2.getLifeSpuCard() != null && (lifeSpuCard = awemeLJIJJ2.getLifeSpuCard()) != null) {
                            productIdList = lifeSpuCard.getProductIdList();
                        } else {
                            productIdList = null;
                        }
                        eventMapBuilder.appendParam("product_id_list", productIdList);
                        if (awemeLJIJJ2.getLifeSpuCard() == null) {
                            spuCardTag = "";
                        } else {
                            LifeSpuCardStruct lifeSpuCard2 = awemeLJIJJ2.getLifeSpuCard();
                            if (lifeSpuCard2 != null) {
                                spuCardTag = lifeSpuCard2.getSpuCardTag();
                            } else {
                                spuCardTag = null;
                            }
                        }
                        eventMapBuilder.appendParam("product_tag", spuCardTag);
                        if (awemeLJIJJ2.getLifeSpuCard() == null) {
                            productMode = "";
                        } else {
                            LifeSpuCardStruct lifeSpuCard3 = awemeLJIJJ2.getLifeSpuCard();
                            if (lifeSpuCard3 != null) {
                                productMode = lifeSpuCard3.getProductMode();
                            } else {
                                productMode = null;
                            }
                        }
                        eventMapBuilder.appendParam("product_mode", productMode);
                        if (awemeLJIJJ2.getLifeSpuCard() == null) {
                            cardType = "";
                        } else {
                            LifeSpuCardStruct lifeSpuCard4 = awemeLJIJJ2.getLifeSpuCard();
                            if (lifeSpuCard4 != null) {
                                cardType = lifeSpuCard4.getCardType();
                            } else {
                                cardType = null;
                            }
                        }
                        eventMapBuilder.appendParam("product_card_type", cardType);
                        if (awemeLJIJJ2.getLifeSpuCard() == null) {
                            poiId = "";
                        } else {
                            LifeSpuCardStruct lifeSpuCard5 = awemeLJIJJ2.getLifeSpuCard();
                            if (lifeSpuCard5 != null) {
                                poiId = lifeSpuCard5.getPoiId();
                            } else {
                                poiId = null;
                            }
                        }
                        eventMapBuilder.appendParam("poi_id", poiId);
                        eventMapBuilder.appendParam("product_card_id", awemeLJIJJ2.getAid());
                        if (awemeLJIJJ2.getLifeSpuCard() == null) {
                            sortId = "";
                        } else {
                            LifeSpuCardStruct lifeSpuCard6 = awemeLJIJJ2.getLifeSpuCard();
                            if (lifeSpuCard6 != null) {
                                sortId = lifeSpuCard6.getSortId();
                            } else {
                                sortId = null;
                            }
                        }
                        eventMapBuilder.appendParam("product_card_sort_id", sortId);
                        if (awemeLJIJJ2.getLifeSpuCard() == null) {
                            reqId = "";
                        } else {
                            LifeSpuCardStruct lifeSpuCard7 = awemeLJIJJ2.getLifeSpuCard();
                            if (lifeSpuCard7 != null) {
                                reqId = lifeSpuCard7.getReqId();
                            } else {
                                reqId = null;
                            }
                        }
                        eventMapBuilder.appendParam("product_card_req_id", reqId);
                    }
                    FeedParam feedParamLJJIL = LJIILL().LJJIL();
                    if (Intrinsics.areEqual("recommend_page", C549580LaD.LIZ(LJIILL()))) {
                        eventMapBuilder.appendParam("rec_from_group_id", feedParamLJJIL.getFromGroupId());
                        eventMapBuilder.appendParam("process_id", feedParamLJJIL.getProcessId());
                        if (feedParamLJJIL.getAid() != null && Intrinsics.areEqual(feedParamLJJIL.getAid(), awemeLJIJJ2.getAid())) {
                            if (feedParamLJJIL.getExtra() == null) {
                                str2 = "";
                            } else {
                                str2 = feedParamLJJIL.getExtra().get("recommend_rank");
                            }
                            eventMapBuilder.appendParam("recommend_rank", str2);
                            i2 = 1;
                        } else {
                            eventMapBuilder.appendParam("from_gid", feedParamLJJIL.getAid());
                            i2 = 0;
                        }
                        eventMapBuilder.appendParam("is_outer", i2);
                        eventMapBuilder.appendParam("from_gid", feedParamLJJIL.getAid());
                        eventMapBuilder.appendParam("item_rank", LJIILL().Iw().LJIJJLI() + 1);
                        eventMapBuilder.appendParam("flow_type", ProfileManager.VERSION);
                        eventMapBuilder.appendParam("previous_page", LJIILL().Iw().LJJI());
                    }
                    long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                    long duration = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration();
                    if (duration > 0) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(((currentPosition * 1.0f) / duration) * 100);
                    } else {
                        iRoundToInt = 0;
                    }
                    eventMapBuilder.appendParam("click_trans_video_time", currentPosition);
                    eventMapBuilder.appendParam("click_trans_video_pct", iRoundToInt);
                    PoiMobServiceImpl.LJJIJIL().LJJIJIIJIL(eventMapBuilder, awemeLJIJJ2.getPoiStruct());
                    IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
                    if (iPadCommonServiceLIZJ != null && iPadCommonServiceLIZJ.isPad()) {
                        eventMapBuilder.appendParam("hotzone_dismiss", iPadCommonServiceLIZJ.LJJII());
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_trans_layer", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.detail.ultra.component.extra.LongPressComponent", "com.ss.android.ugc.aweme.detail.ultra.component.extra.LongPressComponent", "enterDislikeMode", "(Lcom/ss/android/ugc/aweme/feed/event/DislikeAwemeEvent;FFLjava/lang/String;I)V", "0");
                    HashMap map = new HashMap();
                    if ((Intrinsics.areEqual("general_search", C549580LaD.LIZ(LJIILL())) || Intrinsics.areEqual("search_result", C549580LaD.LIZ(LJIILL())) || Intrinsics.areEqual("search_experience", C549580LaD.LIZ(LJIILL()))) && (SearchLongPressPanelExp.LIZ() || LPPFunctionConfig.LIZIZ())) {
                        longPressPanelSubSceneEnum = LongPressPanelSubSceneEnum.SEARCH_INNER;
                        JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(LJIILL().Iw().LJIJJ(), LJIILL().getActivity());
                        map.put("is_inner", ProfileManager.VERSION);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(searchParamsFromPipeline);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        map.put("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    } else {
                        longPressPanelSubSceneEnum = null;
                    }
                    if (Intrinsics.areEqual("general_search", C549580LaD.LIZ(LJIILL()))) {
                        str4 = "search_result_all_video";
                    } else if (Intrinsics.areEqual("search_result", C549580LaD.LIZ(LJIILL())) || (Intrinsics.areEqual("search_experience", C549580LaD.LIZ(LJIILL())) && SearchLongPressPanelExp.LIZ())) {
                        str4 = "search_result_video_video";
                    }
                    boolean zBooleanValue2 = false;
                    LongPressDialogMobBean longPressDialogMobBean = new LongPressDialogMobBean(0);
                    longPressDialogMobBean.LJII(feedParamLJJIL.getSearchId());
                    longPressDialogMobBean.LJI(feedParamLJJIL.getFromGroupId());
                    longPressDialogMobBean.LJIIIIZZ(feedParamLJJIL.getSearchKeyword());
                    longPressDialogMobBean.LJIIIZ(feedParamLJJIL.getSearchResultId());
                    if (awemeLJIJJ2.getOtherParam("extra_key_im_filter_group_chat") != null) {
                        Object otherParam = awemeLJIJJ2.getOtherParam("extra_key_im_filter_group_chat");
                        Intrinsics.checkNotNullExpressionValue(otherParam, "getOtherParam(...)");
                        zBooleanValue = ((Boolean) otherParam).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (awemeLJIJJ2.getOtherParam("extra_key_filter_im_share") != null) {
                        Object otherParam2 = awemeLJIJJ2.getOtherParam("extra_key_filter_im_share");
                        Intrinsics.checkNotNullExpressionValue(otherParam2, "getOtherParam(...)");
                        zBooleanValue2 = ((Boolean) otherParam2).booleanValue();
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("chat_type", feedParamLJJIL.getImChatType());
                    LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
                    builder.LIZJ(awemeLJIJJ2);
                    builder.LJIIIIZZ(str3);
                    builder.LJII(C549580LaD.LIZ(LJIILL()));
                    builder.LJJLIIIJL(LJIILL().Iw().LJJI());
                    builder.LJJLIIIJLJLI(C549580LaD.LIZ(LJIILL()));
                    builder.LIZ(str4);
                    builder.LJIIJJI(map);
                    builder.LJJLIIJ(feedParamLJJIL.getTabName());
                    builder.LJJJLIIL(longPressDialogMobBean);
                    builder.LIZIZ(event.LJIIL);
                    builder.LJJLIIIJJI(new ALambdaS1008S0100000_22(this, 3));
                    builder.LJIILIIL(zBooleanValue2);
                    builder.LJIIJ(bundle);
                    builder.LJIIL(zBooleanValue);
                    LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
                    LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
                    LongPressPanelParams longPressPanelParamsLIZ = LongPressPanelParams.Companion.LIZ(longPressDialogConfig, null);
                    longPressPanelParamsLIZ.P = str3;
                    longPressPanelParamsLIZ.w = f;
                    longPressPanelParamsLIZ.x = f2;
                    longPressPanelParamsLIZ.f9890O = event.LJIIIIZZ;
                    longPressPanelParamsLIZ.e = event.LJIILIIL;
                    if (longPressPanelSubSceneEnum != null) {
                        longPressPanelParamsLIZ.LJIIJ(longPressPanelSubSceneEnum);
                    }
                    if (!event.LJIILJJIL && LongPressPanelLauncher.LIZ(longPressPanelParamsLIZ.getAweme(), longPressPanelParamsLIZ.b)) {
                        return;
                    }
                    Fragment fragment = LJIILL().getFragment();
                    longPressPanelParamsLIZ.l = new ADListenerS713S0100000_29(this, 3);
                    if (!LongPressPanelLauncher.launch(fragment, longPressPanelParamsLIZ, LJIILL().R90())) {
                        Dialog dialogNewOptionsDialog = BusinessComponentServiceUtils.newOptionsDialog(LJIILL().getActivity(), longPressDialogConfig);
                        Intrinsics.checkNotNullExpressionValue(dialogNewOptionsDialog, "newOptionsDialog(...)");
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogNewOptionsDialog, new ADListenerS713S0100000_29(this, 4));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogNewOptionsDialog);
                    }
                }
            }
        }
    }
}
