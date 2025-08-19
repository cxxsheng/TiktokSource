package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C010T;
import X.C0MPM;
import X.C1748690vUu;
import X.C388101Wa;
import X.C388201Wb;
import X.C559630LqQ;
import X.C576750Mcw;
import X.InterfaceC1745800vQF;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ImBulletMsgAddHostGuestState;
import com.ss.android.ugc.aweme.im.abtest.ImGroupIncentiveCardHintOpt;
import com.ss.android.ugc.aweme.im.bullet.bean.AwemeInfo;
import com.ss.android.ugc.aweme.im.bullet.bean.LiveInfo;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatCardHintSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABContentParseOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMBulletCardHintV2OptSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ContentWithAwemeState;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class ImBulletViewContent extends BaseContent implements ContentWithAwemeState {
    public static final Companion Companion = new Companion();
    public static GetShopGuideInfoResponse shopGuideInfoRecord;

    @SerializedName("ab_params")
    public final AbParams abParams;

    @SerializedName("aweme_info")
    public AwemeInfo awemeInfo;

    @SerializedName("log_params")
    public final Map<String, String> bulletLogParams;

    @SerializedName("cover_url")
    public final UrlModel coverUrlDeprecated;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description = "";

    @SerializedName("im_dynamic_patch")
    public ImDynamicPatch imDynamicPatch;

    @SerializedName("is_system_type")
    public final Boolean isSystemType;

    @SerializedName("item_id")
    public final String itemIdDeprecated;

    @SerializedName("live_info")
    public final LiveInfo liveInfo;

    @SerializedName("push_detail")
    public final String pushDetail;

    @SerializedName("receiver_description")
    public final String receiverDescription;

    @SerializedName("receiver_push_detail")
    public final String receiverPushDetail;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("share_id")
    public String shareId;

    @SerializedName("ui_info")
    public UiInfo uiInfo;
    public transient String validHint;

    public static final class Companion {
    }

    public static /* synthetic */ void getCoverUrl$annotations() {
    }

    @Deprecated(message = "仅用于历史逻辑兼容", replaceWith = @ReplaceWith(expression = "coverUrl", imports = {}))
    public static /* synthetic */ void getCoverUrlDeprecated$annotations() {
    }

    public static /* synthetic */ void getItemId$annotations() {
    }

    @Deprecated(message = "仅用于历史逻辑兼容", replaceWith = @ReplaceWith(expression = "itemId", imports = {}))
    public static /* synthetic */ void getItemIdDeprecated$annotations() {
    }

    public final class AbParams implements Serializable {

        @SerializedName("ab_contents")
        public final Map<String, ImBulletViewContent> abContentMap;

        @SerializedName("ab_key")
        public final String abKey;

        public final Map<String, ImBulletViewContent> getAbContentMap() {
            return this.abContentMap;
        }

        public final String getAbKey() {
            return this.abKey;
        }

        public AbParams() {
        }
    }

    public final class UiInfo implements Serializable {

        @SerializedName("location_type")
        public Integer locationType;

        @SerializedName("style_type")
        public Integer styleType;

        public final Integer getLocationType() {
            return this.locationType;
        }

        public final Integer getStyleType() {
            return this.styleType;
        }

        public final void setLocationType(Integer num) {
            this.locationType = num;
        }

        public final void setStyleType(Integer num) {
            this.styleType = num;
        }

        public UiInfo() {
        }
    }

    public final AbParams getAbParams() {
        return this.abParams;
    }

    public final AwemeInfo getAwemeInfo() {
        return this.awemeInfo;
    }

    public final Map<String, String> getBulletLogParams() {
        return this.bulletLogParams;
    }

    public final String getDescription() {
        return this.description;
    }

    public final ImDynamicPatch getImDynamicPatch() {
        return this.imDynamicPatch;
    }

    public final LiveInfo getLiveInfo() {
        return this.liveInfo;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final String getReceiverDescription() {
        return this.receiverDescription;
    }

    public final String getReceiverPushDetail() {
        return this.receiverPushDetail;
    }

    public final String getSchema() {
        return this.schema;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        return this.pushDetail;
    }

    public final String getShareId() {
        return this.shareId;
    }

    public final UiInfo getUiInfo() {
        return this.uiInfo;
    }

    public final Boolean isSystemType() {
        return this.isSystemType;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ContentWithAwemeState
    public boolean getNeedMobError() {
        return ContentWithAwemeState.DefaultImpls.getNeedMobError(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ContentWithAwemeState
    public String getAuthorNickName() {
        AwemeInfo awemeInfo = this.awemeInfo;
        if (awemeInfo != null) {
            return awemeInfo.getAuthorNickname();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ContentWithAwemeState
    public String getAuthorUid() {
        AwemeInfo awemeInfo = this.awemeInfo;
        if (awemeInfo != null) {
            return awemeInfo.getAuthorUid();
        }
        return null;
    }

    public final UrlModel getCoverUrl() {
        UrlModel coverUrl;
        AwemeInfo awemeInfo = this.awemeInfo;
        if (awemeInfo == null || (coverUrl = awemeInfo.getCoverUrl()) == null) {
            return this.coverUrlDeprecated;
        }
        return coverUrl;
    }

    public final String getId() {
        ImDynamicPatch imDynamicPatch = this.imDynamicPatch;
        if (imDynamicPatch != null) {
            return imDynamicPatch.id;
        }
        return null;
    }

    public final String getItemId() {
        String itemId;
        AwemeInfo awemeInfo = this.awemeInfo;
        if (awemeInfo == null || (itemId = awemeInfo.getItemId()) == null) {
            return this.itemIdDeprecated;
        }
        return itemId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("bullet");
        String itemId = getItemId();
        if (itemId != null && itemId.length() != 0) {
            sharePackageLIZ.getExtras().putString("item_id_string", getItemId());
        }
        return sharePackageLIZ;
    }

    public final boolean isBulletAwemeMedia() {
        String itemId = getItemId();
        if (itemId == null || itemId.length() == 0 || !ArraysKt___ArraysKt.contains(C010T.LIZ(), getType())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        int i;
        if (ABContentParseOptExperiment.LIZ() && !TextUtils.isEmpty(this.validHint)) {
            String str = this.validHint;
            if (str == null) {
                return "";
            }
            return str;
        }
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            i = 1;
        } else if (IMShareMsgHintV2OptExp.LIZJ()) {
            i = 2;
        } else {
            i = 0;
        }
        return getMsgHintInner(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
    
        if (r4.LJI() == 0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String checkIncentiveChatActivityHint() {
        /*
            r8 = this;
            boolean r0 = com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting.LIZLLL()
            r2 = 2131837671(0x7f1142e7, float:1.9308544E38)
            if (r0 != 0) goto L12
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            java.lang.String r0 = r0.getString(r2)
            return r0
        L12:
            X.0yGU r0 = X.C1855070yGU.LIZIZ
            X.0yGJ r0 = r0.LJI()
            androidx.lifecycle.MutableLiveData r0 = r0.LJJIII()
            java.lang.Object r5 = r0.getValue()
            X.0vYQ r5 = (X.C1750870vYQ) r5
            r7 = 0
            if (r5 == 0) goto L72
            X.0yGf r4 = r5.LJFF
            r3 = 1
            r6 = 0
            if (r5 == 0) goto L61
            r0 = 2700011(0x2932eb, float:3.783521E-39)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
            java.lang.Integer r0 = r5.LIZLLL
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != r3) goto L3f
            return r7
        L3f:
            r0 = 2
            java.lang.Integer[] r1 = new java.lang.Integer[r0]
            r0 = 2700001(0x2932e1, float:3.783507E-39)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r6] = r0
            r0 = 2700008(0x2932e8, float:3.783517E-39)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r3] = r0
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            java.lang.Integer r0 = r5.LIZLLL
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != r3) goto L61
            goto L69
        L61:
            if (r4 == 0) goto L72
            int r0 = r4.LJI()
            if (r0 != 0) goto L72
        L69:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            java.lang.String r0 = r0.getString(r2)
            return r0
        L72:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent.checkIncentiveChatActivityHint():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public Serializable transformForIntent() {
        Map<String, ImBulletViewContent> abContentMap;
        Collection<ImBulletViewContent> collectionValues;
        ImDynamicPatch imDynamicPatchBuild;
        ImDynamicPatch.Builder builderNewBuilder;
        ImDynamicPatch imDynamicPatchBuild2;
        ImDynamicPatch imDynamicPatch = this.imDynamicPatch;
        if (imDynamicPatch != null) {
            ImDynamicPatch.Builder builderNewBuilder2 = imDynamicPatch.newBuilder();
            if (builderNewBuilder2 != null) {
                imDynamicPatchBuild2 = builderNewBuilder2.build();
            } else {
                imDynamicPatchBuild2 = null;
            }
            this.imDynamicPatch = imDynamicPatchBuild2;
        }
        AbParams abParams = this.abParams;
        if (abParams != null && (abContentMap = abParams.getAbContentMap()) != null && (collectionValues = abContentMap.values()) != null) {
            for (ImBulletViewContent imBulletViewContent : collectionValues) {
                if (imBulletViewContent != null && imBulletViewContent.imDynamicPatch != null) {
                    ImDynamicPatch imDynamicPatch2 = imBulletViewContent.imDynamicPatch;
                    if (imDynamicPatch2 != null && (builderNewBuilder = imDynamicPatch2.newBuilder()) != null) {
                        imDynamicPatchBuild = builderNewBuilder.build();
                    } else {
                        imDynamicPatchBuild = null;
                    }
                    imBulletViewContent.imDynamicPatch = imDynamicPatchBuild;
                }
            }
        }
        return this;
    }

    public final void setImDynamicPatch(ImDynamicPatch imDynamicPatch) {
        this.imDynamicPatch = imDynamicPatch;
    }

    public final void setShareId(String str) {
        this.shareId = str;
    }

    public final void setUiInfo(UiInfo uiInfo) {
        this.uiInfo = uiInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        return getMsgHintInner(i);
    }

    private final String getMsgHintV1(boolean z) {
        if (ABContentParseOptExperiment.LIZ() && !TextUtils.isEmpty(this.validHint)) {
            String str = this.validHint;
            if (str == null) {
                return "";
            }
            return str;
        }
        if (z && C1748690vUu.LIZ(this.receiverDescription)) {
            String str2 = this.receiverDescription;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        return getMsgHint();
    }

    public final void requestShopGuideId(InterfaceC1745800vQF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Observable<GetShopGuideInfoResponse> observableObserveOn = CommonNetApiUtil.LIZ.requestShopGuideInfo().subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread());
        final ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(callback, 805);
        Consumer<? super GetShopGuideInfoResponse> consumer = new Consumer(aLambdaS918S0100000_34) { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS918S0100000_34, "function");
                this.function = aLambdaS918S0100000_34;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.function.invoke(obj);
            }
        };
        final ALambdaS918S0100000_34 aLambdaS918S0100000_342 = new ALambdaS918S0100000_34(callback, 806);
        observableObserveOn.subscribe(consumer, new Consumer(aLambdaS918S0100000_342) { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent$sam$io_reactivex_functions_Consumer$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS918S0100000_342, "function");
                this.function = aLambdaS918S0100000_342;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.function.invoke(obj);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent fillContent(Message message) {
        String abKey;
        Map<String, ImBulletViewContent> abContentMap;
        String asString;
        if (message != null && !CommonExtKt.LJJJJZ(this)) {
            this.validHint = C576750Mcw.LIZ(message).text;
        }
        AbParams abParams = this.abParams;
        if (abParams != null && (abKey = abParams.getAbKey()) != null && abKey.length() != 0 && (abContentMap = abParams.getAbContentMap()) != null && !abContentMap.isEmpty()) {
            try {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) ConfigCenter.getInstance().getValueByKey(abParams.getAbKey(), false);
                if (jsonPrimitive != null) {
                    asString = jsonPrimitive.getAsString();
                } else {
                    asString = null;
                }
                ImBulletViewContent imBulletViewContent = abParams.getAbContentMap().get(asString);
                if (imBulletViewContent == null) {
                    return this;
                }
                return imBulletViewContent;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.imb5", "fil1con2", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
                return this;
            }
        }
        return this;
    }

    public final void repairAwemeInfo(AwemeInfo filler) {
        Integer shareWithTime;
        Integer shareWithTime2;
        Intrinsics.checkNotNullParameter(filler, "filler");
        AwemeInfo awemeInfo = this.awemeInfo;
        if (awemeInfo == null) {
            this.awemeInfo = filler;
            return;
        }
        String authorNickname = awemeInfo.getAuthorNickname();
        if (authorNickname == null) {
            authorNickname = filler.getAuthorNickname();
        }
        awemeInfo.setAuthorNickname(authorNickname);
        AwemeInfo awemeInfo2 = this.awemeInfo;
        if (awemeInfo2 != null) {
            String authorUid = awemeInfo2.getAuthorUid();
            if (authorUid == null) {
                authorUid = filler.getAuthorUid();
            }
            awemeInfo2.setAuthorUid(authorUid);
        }
        AwemeInfo awemeInfo3 = this.awemeInfo;
        if (awemeInfo3 != null) {
            String itemId = awemeInfo3.getItemId();
            if (itemId == null) {
                itemId = filler.getItemId();
            }
            awemeInfo3.setItemId(itemId);
        }
        AwemeInfo awemeInfo4 = this.awemeInfo;
        if (awemeInfo4 != null) {
            UrlModel coverUrl = awemeInfo4.getCoverUrl();
            if (coverUrl == null) {
                coverUrl = filler.getCoverUrl();
            }
            awemeInfo4.setCoverUrl(coverUrl);
        }
        AwemeInfo awemeInfo5 = this.awemeInfo;
        if (awemeInfo5 == null) {
            return;
        }
        int iIntValue = -1;
        Integer shareWithTime3 = awemeInfo5.getShareWithTime();
        if (shareWithTime3 != null && shareWithTime3.intValue() > 0) {
            AwemeInfo awemeInfo6 = this.awemeInfo;
            if (awemeInfo6 != null && (shareWithTime2 = awemeInfo6.getShareWithTime()) != null) {
                iIntValue = shareWithTime2.intValue();
            }
            shareWithTime = Integer.valueOf(iIntValue);
        } else {
            shareWithTime = filler.getShareWithTime();
        }
        awemeInfo5.setShareWithTime(shareWithTime);
    }

    private final String getMsgHintInner(int i) {
        C388201Wb c388201Wb;
        boolean z;
        boolean z2;
        try {
            C388101Wa c388101Wa = IMBulletCardHintV2OptSetting.LIZ;
            String aweType = String.valueOf(this.type);
            Intrinsics.checkNotNullParameter(aweType, "aweType");
            Map<String, C388201Wb> mapLIZ = ((C388101Wa) IMBulletCardHintV2OptSetting.LIZIZ.getValue()).LIZ();
            if (mapLIZ == null || (c388201Wb = mapLIZ.get(aweType)) == null) {
                c388201Wb = new C388201Wb(0, new String[0], "");
            }
            String strLIZ = c388201Wb.LIZ();
            boolean z3 = true;
            if (strLIZ == null || strLIZ.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String str = this.description;
                if (str == null) {
                    return "";
                }
                return str;
            }
            String[] strArrLIZIZ = c388201Wb.LIZIZ();
            String str2 = null;
            if (strArrLIZIZ != null) {
                int length = strArrLIZIZ.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    String str3 = strArrLIZIZ[i2];
                    String str4 = this.description;
                    if (str4 != null && StringsKt__StringsJVMKt.startsWith$default(str4, str3, false, 2, null)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        str2 = str3;
                        break;
                    }
                    i2++;
                }
            }
            if (str2 != null && str2.length() != 0) {
                z3 = false;
            }
            if (z3) {
                String str5 = this.description;
                if (str5 == null) {
                    return "";
                }
                return str5;
            }
            return genDesByStyle(i, strLIZ, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.imb5", "getMsgHintInner", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 12);
            String str6 = this.description;
            if (str6 == null) {
                return "";
            }
            return str6;
        }
    }

    private final String genDesByStyle(int i, String str, String str2) {
        String string;
        String strRemovePrefix;
        if (i != 1) {
            if (i != 2) {
                String str3 = this.description;
                if (str3 == null) {
                    return "";
                }
                return str3;
            }
            return str;
        }
        String str4 = this.description;
        if (str4 != null && (strRemovePrefix = StringsKt__StringsKt.removePrefix(str4, (CharSequence) str2)) != null) {
            string = StringsKt__StringsKt.trim((CharSequence) strRemovePrefix).toString();
        } else {
            string = null;
        }
        if (C1748690vUu.LIZ(string)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(' ');
            sb.append(string);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        String searchContent = getSearchContent();
        if (searchContent == null) {
            return "";
        }
        return searchContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        String str2;
        if (ABContentParseOptExperiment.LIZ() && !TextUtils.isEmpty(this.validHint)) {
            String str3 = this.validHint;
            if (str3 == null) {
                return "";
            }
            return str3;
        }
        if (this.type == 110161 && !((Boolean) ImGroupIncentiveCardHintOpt.LIZ.getValue()).booleanValue()) {
            String strCheckIncentiveChatActivityHint = checkIncentiveChatActivityHint();
            if (strCheckIncentiveChatActivityHint != null) {
                return strCheckIncentiveChatActivityHint;
            }
            String strLIZ = IncentiveChatCardHintSetting.LIZ(true, !z);
            if (strLIZ == null) {
                String str4 = this.pushDetail;
                if (str4 == null) {
                    return "";
                }
                return str4;
            }
            return strLIZ;
        }
        if (z2) {
            if (z && C1748690vUu.LIZ(this.receiverPushDetail)) {
                str2 = this.receiverPushDetail;
                if (str2 == null) {
                    return "";
                }
            } else {
                if (IMShareMsgHintV2OptExp.LIZ()) {
                    return getMsgHint();
                }
                str2 = this.pushDetail;
                if (str2 == null) {
                    return "";
                }
            }
            return str2;
        }
        if (((Boolean) ImBulletMsgAddHostGuestState.LIZ.getValue()).booleanValue()) {
            return getMsgHintV1(z);
        }
        String strWrapMsgHint = super.wrapMsgHint(z, z2, str, i, message);
        Intrinsics.checkNotNull(strWrapMsgHint);
        return strWrapMsgHint;
    }
}
