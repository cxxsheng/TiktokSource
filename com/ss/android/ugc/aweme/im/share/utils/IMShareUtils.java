package com.ss.android.ugc.aweme.im.share.utils;

import X.C058D;
import X.C0FF8;
import X.C1082790eAs;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1849180y6z;
import X.C1849320y7D;
import X.C568660MBx;
import X.InterfaceC1866720yZH;
import X.InterfaceC675100QTh;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ShareEmojiPanelComponent;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareInputEmoticonExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.abtest.IMShareCreateGroupFixExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelAddFlow;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareVideoSupportMarkTimeExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class IMShareUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIIIZZ(String str) {
        IMModuleTag iMModuleTag = IMModuleTag.MARK_TIME_SHARE;
        if (str == null) {
            str = "";
        }
        IMLog2.LJIIJ(iMModuleTag, str, null);
    }

    public static ShareEmojiPanelComponent LIZLLL(C1849180y6z params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (ImShareInputEmoticonExp.LIZ()) {
            return new ShareEmojiPanelComponent(params);
        }
        return null;
    }

    public static String LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        sb.append('_');
        sb.append(System.currentTimeMillis());
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(SharePackage sharePackage) {
        if (sharePackage == null) {
            return null;
        }
        Bundle extras = sharePackage.getExtras();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeChapter().LJFF();
        if (!extras.getBoolean("im_share_chapter_show_subtitle")) {
            return null;
        }
        Bundle extras2 = sharePackage.getExtras();
        platformAbility.getAwemeChapter().LJIIIIZZ();
        String string = extras2.getString("im_share_chapter_title");
        if (string == null || string.length() == 0) {
            return null;
        }
        Bundle extras3 = sharePackage.getExtras();
        platformAbility.getAwemeChapter().LIZLLL();
        String strLIZ = C568660MBx.LIZ(C568660MBx.LJ(extras3.getInt("im_share_chapter_start_time")));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("视频将从 ");
        sb.append(strLIZ);
        sb.append((char) 183);
        sb.append(string);
        sb.append(" 开始播放");
        return StringBuilderCache.release(sb);
    }

    public static List LIZJ(boolean z) {
        List<C1082790eAs> listLJIJJ = C1754270vdu.LJFF().LJIJJ();
        if (listLJIJJ != null) {
            ArrayList arrayList = new ArrayList();
            for (C1082790eAs c1082790eAs : listLJIJJ) {
                if (2 == c1082790eAs.LIZJ()) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1082790eAs.LIZIZ());
                    if (conversationLJII != null) {
                        arrayList.add(ConversationExtKt.LLLF(conversationLJII));
                    }
                } else if (1 == c1082790eAs.LIZJ()) {
                    if (z && IMSharePanelAddFlow.LIZ() && c1082790eAs.LIZ() == 1) {
                        IMContact sharePanelFlowContact = PlatformAbility.LIZIZ.getShare().getSharePanelFlowContact();
                        if (sharePanelFlowContact != null) {
                            arrayList.add(sharePanelFlowContact);
                        }
                    } else {
                        C0FF8 c0ff8 = new C0FF8();
                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                        c0ff8.LIZ.LJ = "ShareToastOptimizeView-updateGroupLocalAvatar";
                        c0ff8.LIZ.LIZ = c1082790eAs.LJ();
                        String strLIZLLL = c1082790eAs.LIZLLL();
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LIZIZ = strLIZLLL;
                        IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                        if (iMUserLJJ != null) {
                            arrayList.add(iMUserLJJ);
                        }
                    }
                }
            }
            StringBuilder sb = new StringBuilder("getRecentShareContact end result ");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((IMContact) it.next()).getDisplayName());
            }
            sb.append(arrayList2);
            IMLog.i(sb.toString());
            return arrayList;
        }
        return null;
    }

    public static void LJI(C1082790eAs targetInfo, SimpleDraweeView view) {
        Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
        Intrinsics.checkNotNullParameter(view, "view");
        IMExtKt.LJIJJLI(new ALambdaS549S0200000_24(targetInfo, view, 85), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e = exc;
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJII(SharePackage sharePackage, String scene) {
        String string;
        Bundle extras;
        String string2;
        Bundle extras2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!((Boolean) IMShareCreateGroupFixExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        String str = "";
        if (sharePackage == null || (extras2 = sharePackage.getExtras()) == null || (string = extras2.getString("enter_from")) == null) {
            string = "";
        }
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string2 = extras.getString("enter_method", "")) != null) {
            str = string2;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", string);
        c1849320y7DLJI.LJJIFFI("enter_method", str);
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, scene);
        mobEvent.onEventV3("share_panel_create_group", c1849320y7DLJI.builder());
    }

    public static String LJFF(DmtTextView view, String str, String str2, Context context) {
        int iLastIndexOf$default;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null && str.length() != 0) {
            float fMeasureText = view.getPaint().measureText(str);
            AhaUtil.Companion.getClass();
            float screenWidth = (UIUtils.getScreenWidth(context) - UnitUtils.dp2px(60.0d)) - UnitUtils.dp2px(16.0d);
            if (fMeasureText <= screenWidth || (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, " ", 0, false, 6, (Object) null)) <= 0) {
                return str;
            }
            String strSubstring = str.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("...");
            String strSubstring2 = str.substring(iLastIndexOf$default, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb.append(strSubstring2);
            String strRelease = StringBuilderCache.release(sb);
            float fMeasureText2 = view.getPaint().measureText(strRelease);
            float fMeasureText3 = view.getPaint().measureText(strSubstring);
            while (screenWidth - fMeasureText3 < fMeasureText2 && strSubstring.length() - 1 > 0) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                fMeasureText3 = view.getPaint().measureText(strSubstring);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strSubstring);
            sb2.append(strRelease);
            return StringBuilderCache.release(sb2);
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public static C058D LIZ(final String str, ViewGroup viewGroup, final SharePackage sharePackage, Boolean bool, Boolean bool2) {
        Bundle extras;
        if (viewGroup != null && sharePackage != null && (extras = sharePackage.getExtras()) != null && extras.getInt("share_with_timestamp", -1) >= 1 && sharePackage != null && IMShareVideoSupportMarkTimeExp.LIZ()) {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C058D c058d = new C058D(context);
            final int i = sharePackage.getExtras().getInt("share_with_timestamp", -1);
            boolean z = sharePackage.getExtras().getBoolean("is_select_mark_time_share", false);
            DuxCheckBox duxCheckBox = c058d.a;
            duxCheckBox.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.0mPt
                @Override // X.InterfaceC675100QTh
                public final void LIZ(DuxCheckBox buttonView, boolean z2) {
                    Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                    if (z2) {
                        sharePackage.getExtras().putBoolean("is_select_mark_time_share", true);
                        IMModuleTag iMModuleTag = IMModuleTag.MARK_TIME_SHARE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("panelSource=");
                        sb.append(str);
                        sb.append(": select checkbox, markShareTime: ");
                        sb.append(i);
                        sb.append("(s)");
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        return;
                    }
                    sharePackage.getExtras().putBoolean("is_select_mark_time_share", false);
                    IMModuleTag iMModuleTag2 = IMModuleTag.MARK_TIME_SHARE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("panelSource=");
                    sb2.append(str);
                    sb2.append(" cancel select checkbox");
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                }
            });
            duxCheckBox.setChecked(z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c058d.c, new ACListenerS40S0100000_2(c058d, 2950));
            String string = c058d.getContext().getString(R.string.__res_0x7f1149f4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{C568660MBx.LIZIZ(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            SpannableString spannableString = new SpannableString(str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 1, spannableString.length() - 4, 17);
            c058d.b.setText(spannableString);
            c058d.setAdaptLargeFont(bool);
            c058d.setAdaptDarkMode(bool2);
            viewGroup.addView(c058d);
            return c058d;
        }
        return null;
    }
}
