package com.ss.android.ugc.aweme.commercialize.views;

import X.C787602vf;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.base.ktextension.CJPayBasicExtensionKt;
import com.bytedance.android.ec.common.api.IListenerHandle;
import com.bytedance.android.ec.common.api.IPageStateService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.BottomSheetWebPageServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.model.LandingPageSheet;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.search.SearchXScreenEcomManager;
import com.ss.android.ugc.aweme.commercialize.setting.SearchSoftAdNewEnableSettings;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdUtils;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdManager;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.SearchAdQuestion;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.poi.model.PoiDetailModalView;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class SearchXScreenComponentFactory implements IDetailComponentFactory {
    public static SearchXScreenComponentFactory LIZLLL() {
        return new SearchXScreenComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final String getId() {
        return C787602vf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"general_search", "chat"});
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final IDetailFeedComponent LIZJ(final DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        return new AbsDetailFeedComponent<FeedParam>(detailFeedContext) { // from class: X.19KC
            public SearchXScreenEcomManager b;

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityDestroy() {
                IListenerHandle iListenerHandle;
                super.onActivityDestroy();
                SearchXScreenEcomManager searchXScreenEcomManager = this.b;
                if (searchXScreenEcomManager != null && (iListenerHandle = searchXScreenEcomManager.LIZJ) != null) {
                    iListenerHandle.remove();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v116, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
            /* JADX WARN: Type inference failed for: r0v5, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void afterOnViewCreated(View view, Bundle bundle) {
                AwemeRawAd awemeRawAdLIZIZ;
                C18C6 c18c6;
                AwemeRawAd awemeRawAdLIZIZ2;
                SearchData searchAdData;
                LandingPageSheet landingPageSheet;
                Integer numValueOf;
                AwemeRawAd awemeRawAdLIZIZ3;
                SearchData searchAdData2;
                LandingPageSheet landingPageSheet2;
                Float heightRatio;
                final String openUrl;
                C18C6 c18c62;
                SearchData searchAdData3;
                LandingPageSheet landingPageSheet3;
                AwemeRawAd awemeRawAdLIZIZ4;
                Float keyboardKeyboardShowHeightRatio;
                String chattingMessagePageUid;
                String str;
                String str2;
                String chattingMessagePageUid2;
                AwemeRawAd awemeRawAdLIZIZ5;
                SearchData searchAdData4;
                LandingPageSheet landingPageSheet4;
                AwemeRawAd awemeRawAdLIZIZ6;
                SearchData searchAdData5;
                LandingPageSheet landingPageSheet5;
                Float heightRatio2;
                AwemeRawAd awemeRawAdLIZIZ7;
                SearchData searchAdData6;
                LandingPageSheet landingPageSheet6;
                Intrinsics.checkNotNullParameter(view, "view");
                super.afterOnViewCreated(view, bundle);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? awemeById = AwemeService.LJIJI().getAwemeById(getDetailFeedContext().LJJIL().getAid());
                objectRef.element = awemeById;
                if (awemeById == 0 && Intrinsics.areEqual(getDetailFeedContext().LJJIL().getEventType(), "chat")) {
                    objectRef.element = AwemeService.LJIJI().LJI(getDetailFeedContext().LJJIL().getImRealAwemeId());
                }
                if (AwemeRawAdExtensions.LIZIZ((Aweme) objectRef.element) == null && objectRef.element != 0 && SearchSoftAdNewEnableSettings.LIZ() && (C193I.LJIIJJI(getDetailFeedContext().LJJIL().getEventType()) || Intrinsics.areEqual(getDetailFeedContext().LJJIL().getEventType(), "chat"))) {
                    Aweme aweme = (Aweme) objectRef.element;
                    AwemeRawAdManager.INSTANCE.getClass();
                    AwemeRawAdExtensions.LJIJI(aweme, AwemeRawAdManager.LIZ(aweme));
                    if (AwemeRawAdExtensions.LIZIZ((Aweme) objectRef.element) != null) {
                        ((Aweme) objectRef.element).setAd(true);
                    }
                }
                Aweme aweme2 = (Aweme) objectRef.element;
                if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ.isOpenLandingPageSheet() && !SearchAdUtils.supportGridsStyle((Aweme) objectRef.element)) {
                    if (C21629519e6.LJJJIL((Aweme) objectRef.element)) {
                        C1672940tWj.LIZLLL = System.currentTimeMillis();
                    }
                    Aweme aweme3 = (Aweme) objectRef.element;
                    if (aweme3 != null && (awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (searchAdData6 = awemeRawAdLIZIZ7.getSearchAdData()) != null && (landingPageSheet6 = searchAdData6.getLandingPageSheet()) != null) {
                        c18c6 = C21286218Bt.LIZ(landingPageSheet6.getLandingPageSheetType());
                    } else {
                        c18c6 = new C18C6(0, 300L, 68);
                    }
                    Aweme aweme4 = (Aweme) objectRef.element;
                    AwemeRawAd awemeRawAdLIZIZ8 = null;
                    if (aweme4 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (searchAdData = awemeRawAdLIZIZ2.getSearchAdData()) != null && (landingPageSheet = searchAdData.getLandingPageSheet()) != null && (numValueOf = Integer.valueOf(landingPageSheet.getLandingPageSheetType())) != null) {
                        if (numValueOf.intValue() == 2) {
                            Aweme aweme5 = (Aweme) objectRef.element;
                            if (aweme5 != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && (searchAdData5 = awemeRawAdLIZIZ6.getSearchAdData()) != null && (landingPageSheet5 = searchAdData5.getLandingPageSheet()) != null && (heightRatio2 = landingPageSheet5.getHeightRatio()) != null) {
                                float fFloatValue = heightRatio2.floatValue();
                                if (fFloatValue > 0.0f && fFloatValue <= 1.0f) {
                                    c18c6.LJ((int) (fFloatValue * 100));
                                }
                            }
                            Aweme aweme6 = (Aweme) objectRef.element;
                            if (aweme6 != null) {
                                awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme6);
                            } else {
                                awemeRawAdLIZIZ4 = null;
                            }
                            boolean zLJJJIL = C21629519e6.LJJJIL((Aweme) objectRef.element);
                            Aweme aweme7 = (Aweme) objectRef.element;
                            if (aweme7 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme7)) != null && (searchAdData4 = awemeRawAdLIZIZ5.getSearchAdData()) != null && (landingPageSheet4 = searchAdData4.getLandingPageSheet()) != null) {
                                keyboardKeyboardShowHeightRatio = landingPageSheet4.getKeyboardKeyboardShowHeightRatio();
                            } else {
                                keyboardKeyboardShowHeightRatio = null;
                            }
                            if (AccountProxyService.userService().isLogin() && awemeRawAdLIZIZ4 != null && (chattingMessagePageUid = awemeRawAdLIZIZ4.getChattingMessagePageUid()) != null && chattingMessagePageUid.length() != 0) {
                                IIMService iIMService = IMProxy.get();
                                boolean zAreEqual = Intrinsics.areEqual(getDetailFeedContext().LJJIL().getColumnType(), "dual");
                                if (zLJJJIL) {
                                    if (zAreEqual) {
                                        str = "search_result_double_column_ad_image";
                                        str2 = "click_search_result_double_column_ad_image";
                                    } else {
                                        str = "search_result_ad_image";
                                        str2 = "click_search_result_ad_image";
                                    }
                                } else if (zAreEqual) {
                                    str = "search_result_double_column_ad_video";
                                    str2 = "click_search_result_double_column_ad_video";
                                } else {
                                    str = "search_result_ad_video";
                                    str2 = "click_search_result_ad_video";
                                }
                                SearchAdQuestion searchAdQuestionLIZ = C116R.LIZ(awemeRawAdLIZIZ4);
                                IExternalConversationService conversationService = iIMService.getConversationService();
                                Context context = CJPayBasicExtensionKt.getContext();
                                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                                if (awemeRawAdLIZIZ4 != null) {
                                    chattingMessagePageUid2 = awemeRawAdLIZIZ4.getChattingMessagePageUid();
                                } else {
                                    chattingMessagePageUid2 = null;
                                }
                                c0lkr.LIZIZ = chattingMessagePageUid2;
                                c0lkr.LJI = str;
                                c0lkr.LJII = str2;
                                EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                                businessExtra.setScene(2);
                                businessExtra.setAwemeIsPhoto(zLJJJIL);
                                businessExtra.setAwemeIsSingleLayout(!zAreEqual);
                                businessExtra.setNeedHalfScreen(true);
                                businessExtra.setHalfScreenHeightRate(c18c6.LIZ() / 100.0f);
                                if (keyboardKeyboardShowHeightRatio != null) {
                                    businessExtra.setAutoChangeBiasOnInput(keyboardKeyboardShowHeightRatio.floatValue());
                                }
                                if (searchAdQuestionLIZ != null) {
                                    businessExtra.setSearchAdQuestion(searchAdQuestionLIZ);
                                }
                                c0lkr.LJIIIIZZ = businessExtra;
                                c0lkr.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_ad", ProfileManager.VERSION)));
                                conversationService.LJIILL(context, c0lkr.LIZ(), null);
                                return;
                            }
                            return;
                        }
                        if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                            if (numValueOf.intValue() == 4) {
                                Aweme aweme8 = (Aweme) objectRef.element;
                                if (aweme8 != null) {
                                    awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme8);
                                }
                                final SearchXScreenEcomManager searchXScreenEcomManager = new SearchXScreenEcomManager();
                                searchXScreenEcomManager.LIZ = awemeRawAdLIZIZ8;
                                searchXScreenEcomManager.LIZIZ = view;
                                this.b = searchXScreenEcomManager;
                                if (awemeRawAdLIZIZ8 == null || (openUrl = awemeRawAdLIZIZ8.getOpenUrl()) == null) {
                                    return;
                                }
                                AwemeRawAd awemeRawAd = searchXScreenEcomManager.LIZ;
                                if (awemeRawAd != null && (searchAdData3 = awemeRawAd.getSearchAdData()) != null && (landingPageSheet3 = searchAdData3.getLandingPageSheet()) != null) {
                                    c18c62 = C21286218Bt.LIZ(landingPageSheet3.getLandingPageSheetType());
                                } else {
                                    c18c62 = new C18C6(0, 300L, 68);
                                }
                                View view2 = searchXScreenEcomManager.LIZIZ;
                                if (view2 == null) {
                                    return;
                                }
                                TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0csc
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        IListenerHandle pageStateListener;
                                        String id;
                                        Uri.Builder builderBuildUpon = Uri.parse(openUrl).buildUpon();
                                        SearchXScreenEcomManager searchXScreenEcomManager2 = searchXScreenEcomManager;
                                        builderBuildUpon.appendQueryParameter("fullscreen", "0");
                                        IPageStateService iPageStateService = (IPageStateService) ECSdk.INSTANCE.getService(IPageStateService.class);
                                        String id2 = null;
                                        if (iPageStateService != null) {
                                            pageStateListener = iPageStateService.setPageStateListener(searchXScreenEcomManager2.LJII);
                                        } else {
                                            pageStateListener = null;
                                        }
                                        searchXScreenEcomManager2.LIZJ = pageStateListener;
                                        if (pageStateListener != null) {
                                            id = pageStateListener.getId();
                                        } else {
                                            id = null;
                                        }
                                        if (!TextUtils.isEmpty(id)) {
                                            IListenerHandle iListenerHandle = searchXScreenEcomManager2.LIZJ;
                                            if (iListenerHandle != null) {
                                                id2 = iListenerHandle.getId();
                                            }
                                            builderBuildUpon.appendQueryParameter("page_state_listener_id", id2);
                                        }
                                        SmartRouter.buildRoute(CJPayBasicExtensionKt.getContext(), builderBuildUpon.build().toString()).open();
                                        AdLogService.LJI().onAdEventWithRefer("landing_page", "othershow", searchXScreenEcomManager.LIZ, "seven_split_screen").LJIIIZ();
                                    }
                                }, c18c62.LIZLLL());
                                return;
                            }
                            if (numValueOf.intValue() == 5) {
                                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.167x
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        PoiItemAnchorInfo poiItemAnchorInfo;
                                        int style;
                                        PoiItemAnchorInfo poiItemAnchorInfo2;
                                        PoiExtJsonStruct poiExtJsonStruct;
                                        PoiItemExtStruct poiItemExtStruct;
                                        PoiDetailModalView modalView;
                                        PoiExtJsonStruct poiExtJsonStruct2;
                                        PoiItemExtStruct poiItemExtStruct2;
                                        FragmentActivity activity = getDetailFeedContext().getActivity();
                                        Aweme aweme9 = objectRef.element;
                                        String eventType = getDetailFeedContext().LJJIL().getEventType();
                                        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                                        FeedParam param = getDetailFeedContext().LJJIL();
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                        Intrinsics.checkNotNullParameter(aweme9, "aweme");
                                        Intrinsics.checkNotNullParameter(param, "param");
                                        PoiStruct poiStruct = aweme9.getPoiStruct();
                                        String openUrl2 = null;
                                        if (poiStruct != null && (poiExtJsonStruct2 = poiStruct.poiJsonStruct) != null && (poiItemExtStruct2 = poiExtJsonStruct2.getPoiItemExtStruct()) != null) {
                                            poiItemAnchorInfo = poiItemExtStruct2.getPoiItemAnchorInfo();
                                        } else {
                                            poiItemAnchorInfo = null;
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme9);
                                        if (awemeRawAdLIZIZ9 != null) {
                                            openUrl2 = awemeRawAdLIZIZ9.getOpenUrl();
                                        }
                                        sb.append(openUrl2);
                                        sb.append("&modal_view_ratio=0.75");
                                        String strRelease = StringBuilderCache.release(sb);
                                        if (aweme9.getPoiStruct() == null) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(strRelease);
                                            sb2.append("&modal_view_style=1");
                                            SmartRouter.buildRoute(activity, StringBuilderCache.release(sb2)).open();
                                            return;
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(strRelease);
                                        sb3.append("&modal_view_style=");
                                        if (poiItemAnchorInfo != null && (modalView = poiItemAnchorInfo.getModalView()) != null) {
                                            style = modalView.getStyle();
                                        } else {
                                            style = 0;
                                        }
                                        sb3.append(style);
                                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, StringBuilderCache.release(sb3));
                                        PoiStruct poiStruct2 = aweme9.getPoiStruct();
                                        Intrinsics.checkNotNullExpressionValue(poiStruct2, "getPoiStruct(...)");
                                        PoiStruct poiStruct3 = aweme9.getPoiStruct();
                                        if (poiStruct3 == null || (poiExtJsonStruct = poiStruct3.poiJsonStruct) == null || (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) == null || (poiItemAnchorInfo2 = poiItemExtStruct.getPoiItemAnchorInfo()) == null) {
                                            poiItemAnchorInfo2 = new PoiItemAnchorInfo(Boolean.FALSE, null, CollectionsKt__CollectionsKt.emptyList(), -1, null, null, null, null, new ArrayList(), "", "", "", null, false, null, null, -1, null, null, null, false, null, 0L, 0L, 0L, false, null, null);
                                        }
                                        smartRouteBuildRoute.withParam("poi_bundle", C207663167u.LJ(aweme9, activity, poiStruct2, eventType, poiItemAnchorInfo2, param));
                                        smartRouteBuildRoute.open();
                                    }
                                }, c18c6.LIZLLL());
                                return;
                            } else {
                                if (numValueOf.intValue() != 6) {
                                    return;
                                }
                                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.167v
                                    public CallbackRunnable _d_p;

                                    /* JADX WARN: Removed duplicated region for block: B:119:0x008d A[EXC_TOP_SPLITTER, PHI: r11
                                      0x008d: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:17:0x0078, B:10:0x005a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
                                    @Override // java.lang.Runnable
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void run() {
                                        /*
                                            Method dump skipped, instructions count: 553
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC207664167v.run():void");
                                    }
                                }, c18c6.LIZLLL());
                                return;
                            }
                        }
                        Aweme aweme9 = (Aweme) objectRef.element;
                        if (aweme9 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme9)) != null && (searchAdData2 = awemeRawAdLIZIZ3.getSearchAdData()) != null && (landingPageSheet2 = searchAdData2.getLandingPageSheet()) != null && (heightRatio = landingPageSheet2.getHeightRatio()) != null) {
                            float fFloatValue2 = heightRatio.floatValue();
                            if (fFloatValue2 > 0.0f && fFloatValue2 <= 1.0f) {
                                c18c6.LJ((int) (fFloatValue2 * 100));
                            }
                        }
                        final Aweme aweme10 = (Aweme) objectRef.element;
                        final Bundle bundle2 = new Bundle();
                        bundle2.putInt("search_xscreen_height_ratio", c18c6.LIZ());
                        bundle2.putString("column_type", getDetailFeedContext().LJJIL().getColumnType());
                        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.16LZ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                DialogFragment dialogFragmentLIZJ = BottomSheetWebPageServiceImpl.LIZLLL().LIZJ(bundle2, aweme10);
                                if (dialogFragmentLIZJ != null) {
                                    dialogFragmentLIZJ.show(getDetailFeedContext().getActivity().getSupportFragmentManager(), "SearchXScreenLandPageDialogFragment");
                                }
                            }
                        }, c18c6.LIZLLL());
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!Intrinsics.areEqual(feedParam.getEventType(), "general_search") && !Intrinsics.areEqual(feedParam.getEventType(), "chat")) {
            return false;
        }
        return true;
    }
}
