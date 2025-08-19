package com.ss.android.ugc.aweme.feed.bottombar.novel;

import X.AbstractC1056360dUF;
import X.C1056370dUG;
import X.C1056380dUH;
import X.C1056390dUI;
import X.C1462605hF;
import X.C1891780zDh;
import X.C1EDE;
import Y.ACListenerS0S0600000_24;
import Y.AConsumerS111S0100000_24;
import Y.ADListenerS431S0200000_24;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bottombar.novel.FQNovelBottomBarHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionInfo;
import com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionPopupInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS12S0600000_24;
import kotlin.jvm.internal.ALambdaS26S0600000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class FQNovelBottomBarHelper {
    public static AbstractC1056360dUF LIZ;

    public interface ZlinkApi {
        @GET
        Observable<Object> requestZlink(@Url String str);
    }

    public static boolean LIZLLL() {
        return ThirdApkUtils.isAppInstall(C1891780zDh.LIZ(), "com.dragon.read");
    }

    public static AbstractC1056360dUF LIZJ() {
        AbstractC1056360dUF abstractC1056360dUF = LIZ;
        if (abstractC1056360dUF == null) {
            int i = KevaSpAopHook.getSharedPreferences(C1891780zDh.LIZ(), "SP_NOVEL_BOTTOM_BAR", 0).getInt("KEY_SET_NEVER_MIND", 0);
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        abstractC1056360dUF = C1056390dUI.LIZ;
                    } else {
                        abstractC1056360dUF = C1056380dUH.LIZ;
                    }
                } else {
                    abstractC1056360dUF = C1056370dUG.LIZ;
                }
            } else {
                abstractC1056360dUF = C1056390dUI.LIZ;
            }
            LIZ = abstractC1056360dUF;
        }
        return abstractC1056360dUF;
    }

    public static String LIZ(BottomBarInfo bottomBarInfo) {
        String str;
        HashMap<String, String> map = bottomBarInfo.tracerInfo;
        if (map == null || (str = map.get("related_group_id")) == null) {
            return "";
        }
        return str;
    }

    public static DirectlyDiversionInfo LIZIZ(BottomBarInfo bottomBarInfo) {
        Object objCreateFailure;
        String strOptString;
        Intrinsics.checkNotNullParameter(bottomBarInfo, "<this>");
        String str = bottomBarInfo.extra;
        Object obj = null;
        if (str == null || str.length() <= 0) {
            return null;
        }
        try {
            strOptString = new JSONObject(str).optString("popup_attraction", "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.nov.fq", "gdir3divi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!StringUtilKt.isNotNullOrEmpty(strOptString) || strOptString == null) {
            return null;
        }
        objCreateFailure = (DirectlyDiversionInfo) GsonUtil.fromJson(strOptString, DirectlyDiversionInfo.class);
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (DirectlyDiversionInfo) obj;
    }

    public static void LJFF(String str) {
        if (StringUtilKt.isNotNullOrEmpty(str) && str != null) {
            ((ZlinkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ZlinkApi.class)).requestZlink(str).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04ZF
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                }
            }, new AConsumerS111S0100000_24(AFLambdaS356S0000000_4.get$arr$(279), 36));
        }
    }

    public static void LJI(AbstractC1056360dUF value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ = value;
        int i = 0;
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C1891780zDh.LIZ(), "SP_NOVEL_BOTTOM_BAR", 0).edit();
        if (!Intrinsics.areEqual(value, C1056390dUI.LIZ)) {
            if (Intrinsics.areEqual(value, C1056370dUG.LIZ)) {
                i = 1;
            } else if (Intrinsics.areEqual(value, C1056380dUH.LIZ)) {
                i = 2;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        editorEdit.putInt("KEY_SET_NEVER_MIND", i).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel, com.bytedance.dux.panel.DuxBasicPanelFragment] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel, com.bytedance.dux.panel.DuxBasicPanelFragment] */
    /* JADX WARN: Type inference failed for: r9v2, types: [T, com.bytedance.dux.infopanel.action.IDuxInfoPanelActionView, com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView] */
    public static void LJII(final AppCompatActivity appCompatActivity, final VideoItemParams videoItemParams, final BottomBarInfo barInfo) throws Resources.NotFoundException {
        final DirectlyDiversionInfo directlyDiversionInfoLIZIZ;
        String style;
        String stayBtnText;
        String btnStr;
        String rememberStr;
        boolean z;
        String headerUrl;
        String title;
        String content;
        String aid;
        String style2;
        String title2;
        String content2;
        String thumbUrl;
        String bookBackgroundUrl;
        String scoreMaskUrl;
        String scoreText;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        if (appCompatActivity == null || (directlyDiversionInfoLIZIZ = LIZIZ(barInfo)) == null) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        DirectlyDiversionPopupInfo popupInfo = directlyDiversionInfoLIZIZ.getPopupInfo();
        if (popupInfo != null) {
            style = popupInfo.getStyle();
        } else {
            style = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(style)) {
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            C1462605hF c1462605hF = new C1462605hF(appCompatActivity, null);
            new ALambdaS26S0600000_24(directlyDiversionInfoLIZIZ, (DirectlyDiversionInfo) objectRef2, (Ref.ObjectRef<DuxInfoPanelDoubleBtnWithCheckBoxActionView>) videoItemParams, (VideoItemParams) barInfo, (BottomBarInfo) appCompatActivity, (AppCompatActivity) objectRef, (Ref.ObjectRef<DuxBasicPanel>) 0).invoke(c1462605hF.a);
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"text_button_v2", "text_v2"});
            DirectlyDiversionPopupInfo popupInfo2 = directlyDiversionInfoLIZIZ.getPopupInfo();
            if (popupInfo2 != null) {
                style2 = popupInfo2.getStyle();
            } else {
                style2 = null;
            }
            if (CollectionsKt___CollectionsKt.contains(listListOf, style2)) {
                DirectlyDiversionPopupInfo popupInfo3 = directlyDiversionInfoLIZIZ.getPopupInfo();
                if (popupInfo3 != null) {
                    thumbUrl = popupInfo3.getThumbUrl();
                } else {
                    thumbUrl = null;
                }
                DirectlyDiversionPopupInfo popupInfo4 = directlyDiversionInfoLIZIZ.getPopupInfo();
                if (popupInfo4 != null) {
                    bookBackgroundUrl = popupInfo4.getBookBackgroundUrl();
                } else {
                    bookBackgroundUrl = null;
                }
                DirectlyDiversionPopupInfo popupInfo5 = directlyDiversionInfoLIZIZ.getPopupInfo();
                if (popupInfo5 != null) {
                    scoreMaskUrl = popupInfo5.getScoreMaskUrl();
                } else {
                    scoreMaskUrl = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                DirectlyDiversionPopupInfo popupInfo6 = directlyDiversionInfoLIZIZ.getPopupInfo();
                if (popupInfo6 != null) {
                    scoreText = popupInfo6.getScoreText();
                } else {
                    scoreText = null;
                }
                sb.append(scoreText);
                sb.append((char) 20998);
                String strRelease = StringBuilderCache.release(sb);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) thumbUrl);
                lightenImageRequestBuilderLoad.intoImageView(c1462605hF.b);
                lightenImageRequestBuilderLoad.display();
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) bookBackgroundUrl);
                lightenImageRequestBuilderLoad2.intoImageView(c1462605hF.c);
                lightenImageRequestBuilderLoad2.display();
                LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load((Object) scoreMaskUrl);
                lightenImageRequestBuilderLoad3.intoImageView(c1462605hF.d);
                lightenImageRequestBuilderLoad3.display();
                c1462605hF.e.setText(strRelease);
                c1462605hF.h.setVisibility(0);
            }
            DirectlyDiversionPopupInfo popupInfo7 = directlyDiversionInfoLIZIZ.getPopupInfo();
            if (popupInfo7 == null || (title2 = popupInfo7.getTitle()) == null) {
                title2 = "";
            }
            c1462605hF.f.setText(title2);
            DirectlyDiversionPopupInfo popupInfo8 = directlyDiversionInfoLIZIZ.getPopupInfo();
            if (popupInfo8 != null) {
                content2 = popupInfo8.getContent();
            } else {
                content2 = null;
            }
            c1462605hF.g.setText(content2);
            builder.content(c1462605hF);
            builder.autoSwitchDayNight(true);
            builder.allowHeaderFloating(true);
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(appCompatActivity, new ACListenerS0S0600000_24(videoItemParams, barInfo, directlyDiversionInfoLIZIZ, appCompatActivity, objectRef, objectRef2, 2), null, false, false, 28, null);
            if (TiktokSkinHelper.isNightMode()) {
                basicPanelDefaultHeader.LJIIIZ();
            }
            builder.header(basicPanelDefaultHeader);
            builder.LIZ(new C1EDE() { // from class: X.0crH
                @Override // X.C1EDE
                public final void LIZJ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // X.C1EDE
                public final void LIZLLL(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5) {
                        FQNovelBottomBarHelper.LJIIIIZZ(videoItemParams, barInfo, directlyDiversionInfoLIZIZ, appCompatActivity, objectRef, objectRef2, C1032190crG.LIZ);
                    }
                }
            });
            builder.backgroundDimEnable(true);
            ADListenerS431S0200000_24 aDListenerS431S0200000_24 = new ADListenerS431S0200000_24(objectRef, objectRef2, 1);
            builder.getClass();
            builder.LJIIJJI = aDListenerS431S0200000_24;
            builder.LJIILL = true;
            ?? Build = builder.build();
            objectRef.element = Build;
            Build.setOnDialogBackPressCallback(new ALambdaS12S0600000_24(videoItemParams, barInfo, directlyDiversionInfoLIZIZ, appCompatActivity, objectRef, objectRef2, 0));
            Build.setOutsideClickListener(new ACListenerS0S0600000_24(videoItemParams, barInfo, directlyDiversionInfoLIZIZ, appCompatActivity, objectRef, objectRef2, 3));
            try {
                Build.show(appCompatActivity.getSupportFragmentManager(), "novel_bottom_bar_dialog");
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.nov.fq", "snovdia7covdi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            DuxBasicPanel.Builder builder2 = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(appCompatActivity, 0);
            ?? duxInfoPanelDoubleBtnWithCheckBoxActionView = new DuxInfoPanelDoubleBtnWithCheckBoxActionView(appCompatActivity, null);
            DirectlyDiversionPopupInfo popupInfo9 = directlyDiversionInfoLIZIZ.getPopupInfo();
            if (popupInfo9 != null) {
                stayBtnText = popupInfo9.getStayBtnText();
            } else {
                stayBtnText = null;
            }
            ACListenerS0S0600000_24 aCListenerS0S0600000_24 = new ACListenerS0S0600000_24(videoItemParams, barInfo, directlyDiversionInfoLIZIZ, appCompatActivity, objectRef, objectRef2, 4);
            duxInfoPanelDoubleBtnWithCheckBoxActionView.a.setText(stayBtnText);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxInfoPanelDoubleBtnWithCheckBoxActionView.a, aCListenerS0S0600000_24);
            DirectlyDiversionPopupInfo popupInfo10 = directlyDiversionInfoLIZIZ.getPopupInfo();
            if (popupInfo10 != null) {
                btnStr = popupInfo10.getBtnStr();
            } else {
                btnStr = null;
            }
            duxInfoPanelDoubleBtnWithCheckBoxActionView.LIZ(btnStr, null, new ACListenerS0S0600000_24(videoItemParams, barInfo, directlyDiversionInfoLIZIZ, appCompatActivity, objectRef, objectRef2, 5));
            DirectlyDiversionPopupInfo popupInfo11 = directlyDiversionInfoLIZIZ.getPopupInfo();
            if (popupInfo11 != null) {
                rememberStr = popupInfo11.getRememberStr();
            } else {
                rememberStr = null;
            }
            duxInfoPanelDoubleBtnWithCheckBoxActionView.d.setText(rememberStr);
            objectRef2.element = duxInfoPanelDoubleBtnWithCheckBoxActionView;
            if (TiktokSkinHelper.isNightMode()) {
                duxInfoPanelDoubleBtnWithCheckBoxActionView.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
                duxInfoPanelDoubleBtnWithCheckBoxActionView.a.LIZ(R.style.__res_0x7f1201b3);
                z = true;
                duxInfoPanelDoubleBtnWithCheckBoxActionView.c.setAlwaysLight(true);
            } else {
                z = true;
            }
            duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnWithCheckBoxActionView, z);
            ImageView topBannerView = duxInfoPanelView.getTopBannerView();
            ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = -1;
                marginLayoutParams.height = DuxUnitExtensionKt.LIZJ(appCompatActivity) / 2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topBannerView, marginLayoutParams);
                DirectlyDiversionPopupInfo popupInfo12 = directlyDiversionInfoLIZIZ.getPopupInfo();
                if (popupInfo12 != null) {
                    headerUrl = popupInfo12.getHeaderUrl();
                } else {
                    headerUrl = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load((Object) headerUrl);
                lightenImageRequestBuilderLoad4.intoImageView(topBannerView);
                lightenImageRequestBuilderLoad4.display();
                DirectlyDiversionPopupInfo popupInfo13 = directlyDiversionInfoLIZIZ.getPopupInfo();
                if (popupInfo13 == null || (title = popupInfo13.getTitle()) == null) {
                    title = "";
                }
                duxInfoPanelView.setTitle(title);
                DirectlyDiversionPopupInfo popupInfo14 = directlyDiversionInfoLIZIZ.getPopupInfo();
                if (popupInfo14 != null) {
                    content = popupInfo14.getContent();
                } else {
                    content = null;
                }
                duxInfoPanelView.setDesc(content);
                builder2.content(duxInfoPanelView);
                builder2.allowHeaderFloating(true);
                builder2.header(new BasicPanelDefaultHeader(appCompatActivity, new ACListenerS0S0600000_24(videoItemParams, barInfo, directlyDiversionInfoLIZIZ, appCompatActivity, objectRef, objectRef2, 6), null, false, false, 28, null));
                builder2.LIZ(new C1EDE() { // from class: X.0crI
                    @Override // X.C1EDE
                    public final void LIZJ(View bottomSheet, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    }

                    @Override // X.C1EDE
                    public final void LIZLLL(View bottomSheet, int i) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (i == 5) {
                            FQNovelBottomBarHelper.LJIIIIZZ(videoItemParams, barInfo, directlyDiversionInfoLIZIZ, appCompatActivity, objectRef, objectRef2, C1032190crG.LIZ);
                        }
                    }
                });
                builder2.backgroundDimEnable(true);
                ADListenerS431S0200000_24 aDListenerS431S0200000_242 = new ADListenerS431S0200000_24(objectRef, objectRef2, 2);
                builder2.getClass();
                builder2.LJIIJJI = aDListenerS431S0200000_242;
                ?? Build2 = builder2.build();
                objectRef.element = Build2;
                Build2.setOnDialogBackPressCallback(new ALambdaS12S0600000_24(videoItemParams, barInfo, directlyDiversionInfoLIZIZ, appCompatActivity, objectRef, objectRef2, 1));
                Build2.setOutsideClickListener(new ACListenerS0S0600000_24(videoItemParams, barInfo, directlyDiversionInfoLIZIZ, appCompatActivity, objectRef, objectRef2, 7));
                try {
                    Build2.show(appCompatActivity.getSupportFragmentManager(), "novel_bottom_bar_dialog");
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.bo.nov.fq", "snovdia7log13di", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        String strLIZ = LIZ(barInfo);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("parent_enter_from", "related_novel_bar");
        eventMapBuilderNewBuilder.appendParam("source", eventType);
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("book_id", strLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fanqie_novel_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.novel.FQNovelBottomBarHelper", "com.ss.android.ugc.aweme.feed.bottombar.novel.FQNovelBottomBarHelper", "reportNovelPopupShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJ(String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("parent_enter_from", "related_novel_bar");
        eventMapBuilderNewBuilder.appendParam("source", str);
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("book_id", str3);
        eventMapBuilderNewBuilder.appendParam("clicked_content", str4);
        eventMapBuilderNewBuilder.appendParam("button_name", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fanqie_novel_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.novel.FQNovelBottomBarHelper", "com.ss.android.ugc.aweme.feed.bottombar.novel.FQNovelBottomBarHelper", "reportNovelPopupClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r7, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r8, com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionInfo r9, androidx.appcompat.app.AppCompatActivity r10, kotlin.jvm.internal.Ref.ObjectRef<com.bytedance.dux.panel.DuxBasicPanel> r11, kotlin.jvm.internal.Ref.ObjectRef<com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView> r12) {
        /*
            T r0 = r12.element
            com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView r0 = (com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView) r0
            if (r0 == 0) goto L9d
            com.bytedance.dux.widget.DuxCheckBox r0 = r0.c
            boolean r1 = r0.isChecked()
            r0 = 1
            if (r1 != r0) goto L9d
        Lf:
            r4 = 0
            java.lang.String r3 = ""
            java.lang.String r5 = "getEventType(...)"
            if (r0 == 0) goto L83
            X.0dUG r0 = X.C1056370dUG.LIZ
            LJI(r0)
            java.lang.String r6 = r7.getEventType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            if (r0 == 0) goto L2e
            java.lang.String r2 = r0.getAid()
            if (r2 != 0) goto L2f
        L2e:
            r2 = r3
        L2f:
            java.lang.String r1 = LIZ(r8)
            java.lang.String r0 = "remember_me"
            LJ(r6, r2, r1, r0, r4)
        L38:
            java.lang.String r0 = r9.getZlink()
            LJFF(r0)
            boolean r0 = LIZLLL()
            if (r0 == 0) goto L7d
            java.lang.String r0 = r9.getAppScheme()
            com.ss.android.downloadlib.utils.OpenAppUtils.tryOpenByUrl(r10, r0)
        L4c:
            java.lang.String r2 = r7.getEventType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L60
            r3 = r0
        L60:
            java.lang.String r1 = LIZ(r8)
            com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionPopupInfo r0 = r9.getPopupInfo()
            if (r0 == 0) goto L6e
            java.lang.String r4 = r0.getBtnStr()
        L6e:
            java.lang.String r0 = "go_to_app"
            LJ(r2, r3, r1, r0, r4)
            T r0 = r11.element
            androidx.fragment.app.DialogFragment r0 = (androidx.fragment.app.DialogFragment) r0
            if (r0 == 0) goto L7c
            r0.dismiss()
        L7c:
            return
        L7d:
            java.lang.String r0 = "com.dragon.read"
            com.ss.android.downloadlib.utils.OpenAppUtils.tryOpenMarket(r10, r0)
            goto L4c
        L83:
            com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionPopupInfo r0 = r9.getPopupInfo()
            if (r0 == 0) goto L9b
            java.lang.String r1 = r0.getRememberAction()
        L8d:
            java.lang.String r0 = "reverse"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L38
            X.0dUG r0 = X.C1056370dUG.LIZ
            LJI(r0)
            goto L38
        L9b:
            r1 = r4
            goto L8d
        L9d:
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.novel.FQNovelBottomBarHelper.LJIIIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.model.BottomBarInfo, com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionInfo, androidx.appcompat.app.AppCompatActivity, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r7, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r8, com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionInfo r9, androidx.appcompat.app.AppCompatActivity r10, kotlin.jvm.internal.Ref.ObjectRef<com.bytedance.dux.panel.DuxBasicPanel> r11, kotlin.jvm.internal.Ref.ObjectRef<com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView> r12, X.AbstractC1032170crE r13) {
        /*
            T r0 = r12.element
            com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView r0 = (com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView) r0
            if (r0 == 0) goto Lc5
            com.bytedance.dux.widget.DuxCheckBox r0 = r0.c
            boolean r1 = r0.isChecked()
            r0 = 1
            if (r1 != r0) goto Lc5
        Lf:
            r2 = 0
            java.lang.String r1 = ""
            java.lang.String r4 = "getEventType(...)"
            if (r0 == 0) goto L38
            X.0dUH r0 = X.C1056380dUH.LIZ
            LJI(r0)
            java.lang.String r6 = r7.getEventType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            if (r0 == 0) goto L2e
            java.lang.String r5 = r0.getAid()
            if (r5 != 0) goto L2f
        L2e:
            r5 = r1
        L2f:
            java.lang.String r3 = LIZ(r8)
            java.lang.String r0 = "remember_me"
            LJ(r6, r5, r3, r0, r2)
        L38:
            com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionPopupInfo r0 = r9.getPopupInfo()
            if (r0 == 0) goto Lc2
            java.lang.String r3 = r0.getLandingPageStrategy()
        L42:
            java.lang.String r0 = "conservative"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L52
            X.0crA r0 = X.C1032130crA.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 == 0) goto L5b
        L52:
            java.lang.String r0 = r8.schema
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r10, r0)
            r0.open()
        L5b:
            java.lang.String r3 = r7.getEventType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            if (r0 == 0) goto L6f
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L6f
            r1 = r0
        L6f:
            java.lang.String r4 = LIZ(r8)
            X.0crB r0 = X.C1032140crB.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 == 0) goto L9c
            java.lang.String r5 = "appclose"
        L7d:
            X.0crA r0 = X.C1032130crA.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionPopupInfo r0 = r9.getPopupInfo()
            if (r0 == 0) goto L8f
            java.lang.String r2 = r0.getStayBtnText()
        L8f:
            LJ(r3, r1, r4, r5, r2)
            T r0 = r11.element
            androidx.fragment.app.DialogFragment r0 = (androidx.fragment.app.DialogFragment) r0
            if (r0 == 0) goto L9b
            r0.dismiss()
        L9b:
            return
        L9c:
            X.0crG r0 = X.C1032190crG.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 != 0) goto Lbf
            X.0crD r0 = X.C1032160crD.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 != 0) goto Lbf
            X.0crF r0 = X.C1032180crF.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 != 0) goto Lbf
            X.0crA r0 = X.C1032130crA.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 == 0) goto Lc8
            java.lang.String r5 = "stay_page"
            goto L7d
        Lbf:
            java.lang.String r5 = "glide_close"
            goto L7d
        Lc2:
            r3 = r2
            goto L42
        Lc5:
            r0 = 0
            goto Lf
        Lc8:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.novel.FQNovelBottomBarHelper.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.model.BottomBarInfo, com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionInfo, androidx.appcompat.app.AppCompatActivity, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, X.0crE):void");
    }
}
