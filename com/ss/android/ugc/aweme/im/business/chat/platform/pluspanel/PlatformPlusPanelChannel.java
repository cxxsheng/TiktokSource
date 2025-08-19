package com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel;

import X.AbstractC1722200uoB;
import X.C0FQE;
import X.C0FXG;
import X.C16ET;
import X.C1718140uhd;
import X.C1722110uo2;
import X.C1723450uqC;
import X.C1723660uqX;
import X.C1723670uqY;
import X.C1723680uqZ;
import X.C1726060uuP;
import X.C1750190vXK;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C568870MCs;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMPlusPanelCheckAvailCHange;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.CheckResponse;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.PlatformPlusPanelChannel;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.PlusPanelCallbackResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.DynamicApi;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.ActionType;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelBadgeStrategy;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelShowStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.resource.StraExitConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS349S0300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class PlatformPlusPanelChannel extends AbstractC1722200uoB {
    public final PlusPanelStruct LIZIZ;
    public final InputPanelParams LIZJ;
    public final AbstractC1722200uoB LIZLLL;
    public final ServiceComponentSingleConf LJ;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJ() {
        return 0;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJFF() {
        return 0;
    }

    @Override // X.AbstractC1722200uoB
    public final String LIZJ() {
        String channelBadgeText = this.LIZIZ.getChannelBadgeText();
        if (channelBadgeText == null) {
            AbstractC1722200uoB abstractC1722200uoB = this.LIZLLL;
            if (abstractC1722200uoB != null) {
                return abstractC1722200uoB.LIZJ();
            }
            return null;
        }
        return channelBadgeText;
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LIZ() {
        Boolean bool;
        List<StraExitConfig> exitConfig;
        int iIntValue;
        String key;
        if (this.LIZLLL == null) {
            return false;
        }
        Set<String> set = C1723680uqZ.LIZ;
        PlusPanelStruct plusPanelStruct = this.LIZIZ;
        Intrinsics.checkNotNullParameter(plusPanelStruct, "plusPanelStruct");
        if (plusPanelStruct.getPlusPanelBadgeStrategy() == null) {
            bool = Boolean.FALSE;
        } else {
            PlusPanelBadgeStrategy plusPanelBadgeStrategy = plusPanelStruct.getPlusPanelBadgeStrategy();
            if (plusPanelBadgeStrategy != null && (exitConfig = plusPanelBadgeStrategy.getExitConfig()) != null) {
                for (StraExitConfig straExitConfig : exitConfig) {
                    Set<String> set2 = C1723680uqZ.LIZ;
                    Integer plusPanelType = plusPanelStruct.getPlusPanelType();
                    if (plusPanelType != null) {
                        iIntValue = plusPanelType.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    PlusPanelBadgeStrategy plusPanelBadgeStrategy2 = plusPanelStruct.getPlusPanelBadgeStrategy();
                    String str = "";
                    if (plusPanelBadgeStrategy2 == null || (key = plusPanelBadgeStrategy2.getKey()) == null) {
                        key = "";
                    }
                    String exitTrigger = straExitConfig.getExitTrigger();
                    if (exitTrigger != null) {
                        str = exitTrigger;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iIntValue);
                    sb.append(key);
                    sb.append(str);
                    String strRelease = StringBuilderCache.release(sb);
                    IMKevaConfig.Companion.getClass();
                    int multiTypeInputPanelChannelBadgeExitCnt = C1750190vXK.LIZ().getMultiTypeInputPanelChannelBadgeExitCnt(strRelease);
                    if (CollectionsKt___CollectionsKt.contains(C1723680uqZ.LIZ, straExitConfig.getExitTrigger())) {
                        if (multiTypeInputPanelChannelBadgeExitCnt >= straExitConfig.getThreshold()) {
                            bool = Boolean.FALSE;
                            break;
                        }
                    } else if (multiTypeInputPanelChannelBadgeExitCnt > straExitConfig.getThreshold()) {
                        bool = Boolean.FALSE;
                        break;
                    }
                }
                bool = Boolean.TRUE;
            } else {
                bool = Boolean.TRUE;
            }
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return this.LIZLLL.LIZ();
    }

    public final String LJIIIIZZ() throws JSONException, UnsupportedEncodingException {
        int i;
        boolean z;
        String str;
        SingleSessionInfo singleSessionInfo;
        SingleSessionInfo singleSessionInfo2;
        String str2;
        IMChatExt chatExt;
        Integer numValueOf;
        String conversationId = this.LIZJ.LIZ.getConversationId();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        long jLJ = C1754620veT.LJ(conversationId);
        if (this.LIZJ.LIZ.isGroupChat()) {
            i = 2;
        } else {
            i = 1;
        }
        Uri uri = Uri.parse(this.LIZIZ.getAction());
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        Uri.Builder builderPath = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath());
        Iterator<T> it = queryParameterNames.iterator();
        while (true) {
            String str3 = "";
            if (!it.hasNext()) {
                break;
            }
            String str4 = (String) it.next();
            String queryParameter = uri.getQueryParameter(str4);
            if (Intrinsics.areEqual(str4, "url")) {
                Uri.Builder builderAppendQueryParameter = Uri.parse(queryParameter).buildUpon().appendQueryParameter("type", String.valueOf(i)).appendQueryParameter("uid", String.valueOf(jLJ)).appendQueryParameter("cid", conversationId);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enter_from", "chat");
                if (conversationLJII != null) {
                    numValueOf = Integer.valueOf(conversationLJII.getConversationType());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("chat_type", numValueOf);
                if (PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ())) {
                    str3 = "bluev";
                }
                jSONObject.put("group_owner_type", str3);
                jSONObject.put("private_type", C1854550yFe.LJJIIJZLJL(this.LIZJ.LIZ));
                jSONObject.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
                String string = builderAppendQueryParameter.appendQueryParameter("tracker_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                builderPath.appendQueryParameter(str4, string);
            } else {
                builderPath.appendQueryParameter(str4, queryParameter);
            }
        }
        String string2 = builderPath.build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        if (this.LJ != null) {
            boolean z2 = false;
            if (string2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "OTHER_USER_ID", false, 2, (Object) null)) {
                    String singleChatFromUserId = this.LIZJ.LIZ.getSingleChatFromUserId();
                    if (singleChatFromUserId == null) {
                        singleChatFromUserId = "";
                    }
                    string2 = StringsKt__StringsJVMKt.replace$default(string2, "OTHER_USER_ID", singleChatFromUserId, false, 4, (Object) null);
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "OTHER_SEC_ID", false, 2, (Object) null)) {
                    String singleChatFromSecUserId = this.LIZJ.LIZ.getSingleChatFromSecUserId();
                    if (singleChatFromSecUserId == null) {
                        singleChatFromSecUserId = "";
                    }
                    string2 = StringsKt__StringsJVMKt.replace$default(string2, "OTHER_SEC_ID", singleChatFromSecUserId, false, 4, (Object) null);
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "CONVERSATION_ID", false, 2, (Object) null)) {
                    string2 = StringsKt__StringsJVMKt.replace$default(string2, "CONVERSATION_ID", this.LIZJ.LIZ.getConversationId(), false, 4, (Object) null);
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "CONVERSATION_EXTRA_DATA", false, 2, (Object) null)) {
                    try {
                        Map<String, String> logExtras = this.LIZJ.LIZ.getLogExtras();
                        if (logExtras == null || (str = logExtras.get(MiPushMessage.KEY_EXTRA)) == null) {
                            str = "";
                        }
                        String strEncode = URLEncoder.encode(str, "UTF-8");
                        if (strEncode == null) {
                            strEncode = "";
                        }
                        string2 = StringsKt__StringsJVMKt.replace$default(string2, "CONVERSATION_EXTRA_DATA", strEncode, false, 4, (Object) null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.plu10.pla153", "rep", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (string2 != null) {
                    singleSessionInfo = null;
                    if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "PARENT_SCHEMA_EXT", false, 2, (Object) null)) {
                        z2 = true;
                    }
                } else {
                    singleSessionInfo = null;
                }
                if (z2) {
                    try {
                        SessionInfo sessionInfo = this.LIZJ.LIZ;
                        if (sessionInfo instanceof SingleSessionInfo) {
                            singleSessionInfo2 = (SingleSessionInfo) sessionInfo;
                        } else {
                            singleSessionInfo2 = singleSessionInfo;
                        }
                        if (singleSessionInfo2 == null || (chatExt = singleSessionInfo2.getChatExt()) == null || (str2 = chatExt.ext) == null) {
                            str2 = "";
                        }
                        String strEncode2 = URLEncoder.encode(str2, "UTF-8");
                        if (strEncode2 == null) {
                            strEncode2 = "";
                        }
                        string2 = StringsKt__StringsJVMKt.replace$default(string2, "PARENT_SCHEMA_EXT", strEncode2, false, 4, (Object) singleSessionInfo);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.pla.plu10.pla153", "rep", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            if (string2 == null) {
                return "";
            }
            return string2;
        }
        return string2;
    }

    @Override // X.AbstractC1722200uoB
    public final void LJI(String identifier) {
        String key;
        int iIntValue;
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Set<String> set = C1723680uqZ.LIZ;
        PlusPanelStruct plusPanelStruct = this.LIZIZ;
        Intrinsics.checkNotNullParameter(plusPanelStruct, "plusPanelStruct");
        if (plusPanelStruct.getPlusPanelBadgeStrategy() != null) {
            Integer plusPanelType = plusPanelStruct.getPlusPanelType();
            PlusPanelBadgeStrategy plusPanelBadgeStrategy = plusPanelStruct.getPlusPanelBadgeStrategy();
            if (plusPanelBadgeStrategy != null) {
                key = plusPanelBadgeStrategy.getKey();
            } else {
                key = null;
            }
            if (plusPanelType != null) {
                iIntValue = plusPanelType.intValue();
            } else {
                iIntValue = 0;
            }
            if (key == null) {
                key = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iIntValue);
            sb.append(key);
            sb.append(identifier);
            String strRelease = StringBuilderCache.release(sb);
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setMultiTypeInputPanelChannelBadgeExitCnt(strRelease, C1750190vXK.LIZ().getMultiTypeInputPanelChannelBadgeExitCnt(strRelease) + 1);
        }
    }

    public final void LJIIJJI(float f, View view) {
        int i;
        if (view == null) {
            return;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        Paint paint = shapeDrawable.getPaint();
        Context context = view.getContext();
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ && this.LIZJ.LIZLLL) {
            i = R.color.__res_0x7f060eb1;
        } else {
            i = R.color.__res_0x7f060eb0;
        }
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        view.setBackground(shapeDrawable);
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) throws Throwable {
        int conversationType;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Integer showStatus = this.LIZIZ.getShowStatus();
        int status = PlusPanelShowStatus.Show.getStatus();
        if (((showStatus != null && showStatus.intValue() == status) || ((Boolean) IMPlusPanelCheckAvailCHange.LIZ.getValue()).booleanValue()) && Intrinsics.areEqual(this.LIZIZ.getNeedCheckAvailable(), Boolean.TRUE)) {
            final ALambdaS349S0300000_34 aLambdaS349S0300000_34 = new ALambdaS349S0300000_34(this, context, fragment, 4);
            SessionInfo sessionInfo = this.LIZJ.LIZ;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
            ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
            String conversationId = sessionInfo.getConversationId();
            if (conversationLJII != null) {
                conversationType = conversationLJII.getConversationType();
            } else {
                conversationType = IMEnum.ConversationType.SINGLE_CHAT;
            }
            Integer numValueOf = Integer.valueOf(conversationType);
            Integer plusPanelType = this.LIZIZ.getPlusPanelType();
            if (conversationLJII != null) {
                lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
            } else {
                lValueOf = null;
            }
            Map<String, String> checkExt = this.LIZIZ.getCheckExt();
            if (checkExt == null) {
                checkExt = new LinkedHashMap<>();
            }
            Single.fromObservable(chatRoomApi.checkPlusPanelEntrance(conversationId, numValueOf, plusPanelType, lValueOf, checkExt)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<CheckResponse>() { // from class: X.0LUp
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    aLambdaS349S0300000_34.invoke(Boolean.FALSE, "网络错误，请稍后再试");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("panel channel checkAvailable failed...\n");
                    sb.append(e.getMessage());
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(CheckResponse checkResponse) {
                    boolean zLIZIZ;
                    String strLIZ;
                    CheckResponse t2 = checkResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Function2<Boolean, String, Unit> function2 = aLambdaS349S0300000_34;
                    C548030LUo availableResult = t2.getAvailableResult();
                    if (availableResult != null) {
                        zLIZIZ = availableResult.LIZIZ();
                    } else {
                        zLIZIZ = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zLIZIZ);
                    C548030LUo availableResult2 = t2.getAvailableResult();
                    if (availableResult2 != null) {
                        strLIZ = availableResult2.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    function2.invoke(boolValueOf, strLIZ);
                }
            });
            return true;
        }
        LJIIIZ(context, fragment);
        return true;
    }

    public final void LJIIJ(float f, View view) {
        String iconBgLight;
        if (view == null) {
            return;
        }
        C1723670uqY c1723670uqY = ABIMExperienceOptPart1.LIZ;
        PlusPanelStruct plusPanelStruct = this.LIZIZ;
        Intrinsics.checkNotNullParameter(plusPanelStruct, "plusPanelStruct");
        if (ABIMExperienceOptPart1.LJIILLIIL().LIZ().LJFF()) {
            if (C1865790yXm.LJIILJJIL()) {
                iconBgLight = plusPanelStruct.getIconBgDark();
            } else if (Intrinsics.areEqual(plusPanelStruct.getIconBgLight(), "0D161823")) {
                iconBgLight = StringsKt__StringsJVMKt.replace$default(ABIMExperienceOptPart1.LJIILLIIL().LIZIZ().LJI().LIZIZ(), "#", "", false, 4, (Object) null);
            } else {
                iconBgLight = plusPanelStruct.getIconBgLight();
            }
        } else if (C1865790yXm.LJIILJJIL()) {
            iconBgLight = plusPanelStruct.getIconBgDark();
        } else {
            iconBgLight = plusPanelStruct.getIconBgLight();
        }
        if (iconBgLight != null && iconBgLight.length() > 0 && 1 != 0) {
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(iconBgLight);
            Integer numLJ = C0FXG.LJ(StringBuilderCache.release(sb));
            if (numLJ != null) {
                shapeDrawable.getPaint().setColor(numLJ.intValue());
            }
            view.setBackground(shapeDrawable);
        }
    }

    /* JADX WARN: Type inference failed for: r4v10, types: [X.0uqa] */
    public final void LJIIIZ(final Context context, Fragment fragment) {
        int conversationType;
        Long lValueOf;
        long conversationShortId;
        String strLIZLLL;
        Integer actionType = this.LIZIZ.getActionType();
        int type = ActionType.H5.getType();
        final String str = "";
        if (actionType != null && actionType.intValue() == type) {
            C1726060uuP.LIZIZ(LJIIIIZZ(), "platform_plus_panel_channel");
        } else {
            int type2 = ActionType.Native.getType();
            if (actionType != null && actionType.intValue() == type2) {
                AbstractC1722200uoB abstractC1722200uoB = this.LIZLLL;
                if (abstractC1722200uoB == null) {
                    C16ET c16etLIZ = C1726060uuP.LIZ(LJIIIIZZ(), "platform_plus_panel_channel");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                } else {
                    abstractC1722200uoB.LJII(context, fragment);
                }
            } else {
                int type3 = ActionType.ClickReport.getType();
                if (actionType != null && actionType.intValue() == type3) {
                    ServiceComponentSingleConf serviceComponentSingleConf = this.LJ;
                    if (serviceComponentSingleConf != null) {
                        DynamicApi.LIZ.getClass();
                        DynamicApi dynamicApiLIZ = DynamicApi.Companion.LIZ();
                        String strLIZLLL2 = serviceComponentSingleConf.LIZLLL();
                        String strLIZJ = serviceComponentSingleConf.LIZJ();
                        String strLJIIIZ = serviceComponentSingleConf.LJIIIZ();
                        int i = 1;
                        if (!this.LIZJ.LIZ.isSingleChat()) {
                            i = 2;
                        }
                        Integer numValueOf = Integer.valueOf(i);
                        String conversationId = this.LIZJ.LIZ.getConversationId();
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZJ.LIZ.getConversationId());
                        if (conversationLJII != null) {
                            conversationShortId = conversationLJII.getConversationShortId();
                        } else {
                            conversationShortId = 0;
                        }
                        Long lValueOf2 = Long.valueOf(conversationShortId);
                        String singleChatFromSecUserId = this.LIZJ.LIZ.getSingleChatFromSecUserId();
                        if (singleChatFromSecUserId == null) {
                            singleChatFromSecUserId = "";
                        }
                        Map<String, String> ext = this.LIZIZ.getExt();
                        ?? r4 = new Object() { // from class: X.0uqa

                            @SerializedName("plus_panel_type")
                            public Integer LIZ;

                            public final void LIZ(Integer num) {
                                this.LIZ = num;
                            }
                        };
                        r4.LIZ(this.LIZIZ.getPlusPanelType());
                        Single.fromObservable(dynamicApiLIZ.clickDynamicItem(new C1723660uqX(strLIZLLL2, strLIZJ, strLJIIIZ, numValueOf, conversationId, lValueOf2, singleChatFromSecUserId, ext, null, r4))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.05eb
                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(BaseResponse baseResponse) {
                                BaseResponse it = baseResponse;
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (it.status_code != 0 && !TextUtils.isEmpty(it.status_msg)) {
                                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, it.status_msg, null, null, 0, false, null, false, 252, null);
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
                            @Override // io.reactivex.SingleObserver
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onError(java.lang.Throwable r14) {
                                /*
                                    r13 = this;
                                    java.lang.String r0 = "e"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                                    boolean r0 = r14 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                                    if (r0 == 0) goto L31
                                    r1 = r14
                                    com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r1
                                    java.lang.String r0 = r1.getErrorMsg()
                                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                                    if (r0 != 0) goto L31
                                    com.bytedance.dux.toast.DuxToastV2 r2 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
                                    android.content.Context r3 = r1
                                    java.lang.String r4 = r1.getErrorMsg()
                                    r5 = 0
                                    r7 = 0
                                    r11 = 252(0xfc, float:3.53E-43)
                                    r6 = r5
                                    r8 = r7
                                    r9 = r5
                                    r10 = r7
                                    r12 = r5
                                    com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                                L2a:
                                    r1 = 14
                                    r0 = 0
                                    X.C559630LqQ.LJI(r14, r0, r0, r1)
                                    return
                                L31:
                                    com.bytedance.dux.toast.DuxToastV2 r1 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
                                    android.content.Context r2 = r1
                                    r0 = 2131838249(0x7f114529, float:1.9309716E38)
                                    java.lang.String r3 = r2.getString(r0)
                                    r4 = 0
                                    r6 = 0
                                    r10 = 252(0xfc, float:3.53E-43)
                                    r5 = r4
                                    r7 = r6
                                    r8 = r4
                                    r9 = r6
                                    r11 = r4
                                    com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                                    goto L2a
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1446205eb.onError(java.lang.Throwable):void");
                            }
                        });
                    } else {
                        SessionInfo sessionInfo = this.LIZJ.LIZ;
                        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
                        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
                        String conversationId2 = sessionInfo.getConversationId();
                        if (conversationLJII2 != null) {
                            conversationType = conversationLJII2.getConversationType();
                        } else {
                            conversationType = IMEnum.ConversationType.SINGLE_CHAT;
                        }
                        Integer numValueOf2 = Integer.valueOf(conversationType);
                        Integer plusPanelType = this.LIZIZ.getPlusPanelType();
                        if (conversationLJII2 != null) {
                            lValueOf = Long.valueOf(conversationLJII2.getConversationShortId());
                        } else {
                            lValueOf = null;
                        }
                        Single.fromObservable(chatRoomApi.requestPlusPanelCallback(conversationId2, numValueOf2, plusPanelType, lValueOf, this.LIZIZ.getCheckExt())).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<PlusPanelCallbackResponse>() { // from class: X.0uoy
                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(PlusPanelCallbackResponse t2) {
                                Intrinsics.checkNotNullParameter(t2, "t");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable e) {
                                String errorMsg;
                                ApiServerException apiServerException;
                                Intrinsics.checkNotNullParameter(e, "e");
                                PlatformPlusPanelChannel platformPlusPanelChannel = this.a;
                                Context context2 = context;
                                if (!(e instanceof ApiServerException) || (apiServerException = (ApiServerException) e) == null || (errorMsg = apiServerException.getErrorMsg()) == null) {
                                    errorMsg = "网络错误，请稍后重试";
                                }
                                platformPlusPanelChannel.getClass();
                                C1745020vOz.LJIIIIZZ(context2, errorMsg, 0, 12);
                            }
                        });
                    }
                }
            }
        }
        String title = this.LIZIZ.getTitle();
        if (title == null) {
            title = "";
        }
        SessionInfo sessionInfo2 = this.LIZ.LIZ;
        Intrinsics.checkNotNullParameter(sessionInfo2, "sessionInfo");
        C1849320y7D c1849320y7D = (C1849320y7D) C1722110uo2.LIZ(sessionInfo2);
        c1849320y7D.LJJIFFI("button_name", title);
        c1849320y7D.LJJIFFI("action_type", "button_click");
        C1866710yZG.LJFF("chat_panel_action", c1849320y7D.builder());
        if (ImAbNewReportExperiment.LIZ()) {
            final SessionInfo sessionInfo3 = this.LIZ.LIZ;
            ServiceComponentSingleConf serviceComponentSingleConf2 = this.LJ;
            if (serviceComponentSingleConf2 != null && (strLIZLLL = serviceComponentSingleConf2.LIZLLL()) != null) {
                str = strLIZLLL;
            }
            new C1718140uhd(sessionInfo3, str) { // from class: X.0ujE
                /* JADX WARN: Illegal instructions before constructor call */
                {
                    Intrinsics.checkNotNullParameter(sessionInfo3, "sessionInfo");
                    Intrinsics.checkNotNullParameter(str, "btnId");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("click_");
                    sb.append(str);
                    super(sessionInfo3, "chat_more_panel_btn_click", StringBuilderCache.release(sb));
                }
            }.report();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformPlusPanelChannel(PlusPanelStruct plusPanelStruct, InputPanelParams inputParams, AbstractC1722200uoB abstractC1722200uoB, ServiceComponentSingleConf serviceComponentSingleConf) {
        super(inputParams);
        Intrinsics.checkNotNullParameter(plusPanelStruct, "plusPanelStruct");
        Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        this.LIZIZ = plusPanelStruct;
        this.LIZJ = inputParams;
        this.LIZLLL = abstractC1722200uoB;
        this.LJ = serviceComponentSingleConf;
    }
}
