package com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.processor;

import X.AbstractC1062120ddX;
import X.C0CVR;
import X.C1048150dH0;
import X.C1050820dLJ;
import X.C1051150dLq;
import X.C1052020dNF;
import X.C1061580dcf;
import X.C1061870dd8;
import X.C2082707z4;
import X.InterfaceC1049890dJo;
import X.InterfaceC1051180dLt;
import X.InterfaceC1062090ddU;
import X.InterfaceC1062140ddZ;
import X.InterfaceC1062180ddd;
import Y.AObjectS162S0100000_24;
import android.app.Activity;
import androidx.core.app.ComponentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.jsb.IntAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class DefaultHunterProcessor extends AbstractC1062120ddX {
    public Aweme LJ;

    @Override // X.AbstractC1062120ddX
    public final void LIZ(InterfaceC1062090ddU params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public static final class DefaultHunterExternalImp implements InterfaceC1051180dLt {
        public final InterfaceC1062090ddU a;

        @Override // X.InterfaceC1051180dLt
        public final Function1<Boolean, Unit> LJJJJL() {
            return null;
        }

        @Override // X.InterfaceC1051180dLt
        public final Function1<C2082707z4, Unit> LL() {
            return new ALambdaS908S0100000_24(this, 12);
        }

        @Override // X.InterfaceC1051180dLt
        public final Function1<C1051150dLq, Unit> LLFZ() {
            return new ALambdaS908S0100000_24(this, 13);
        }

        @Override // X.InterfaceC1051180dLt
        public final Function0<Unit> LLIIZ() {
            return new ALambdaS855S0100000_24(this, 20);
        }

        @Override // X.InterfaceC1051180dLt
        public final Function0<Unit> LLLJIL() {
            return new ALambdaS855S0100000_24(this, 19);
        }

        @Override // X.InterfaceC1051180dLt
        public final Function1<C0CVR, Unit> LLLLJ() {
            return new ALambdaS908S0100000_24(this, 11);
        }

        @Override // X.InterfaceC1051180dLt
        public final Function0<Unit> LLLZZIL() {
            return new ALambdaS855S0100000_24(this, 18);
        }

        @Override // X.InterfaceC1051180dLt
        public final Function0<Unit> LLZL() {
            return new ALambdaS855S0100000_24(this, 21);
        }

        @Override // X.InterfaceC1051180dLt
        public final Function0<Unit> f() {
            return new ALambdaS855S0100000_24(this, 17);
        }

        public DefaultHunterExternalImp(InterfaceC1062090ddU jsbParam) {
            Intrinsics.checkNotNullParameter(jsbParam, "jsbParam");
            this.a = jsbParam;
        }
    }

    @Override // X.AbstractC1062120ddX
    public final void LIZIZ(IBDXBridgeContext bridgeContext, CompletionBlock<Object> callback) {
        VideoCommentPageParam videoCommentPageParam;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity != null && (videoCommentPageParam = this.LIZ) != null) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJIILJJIL(ownerActivity, videoCommentPageParam, this.LIZIZ);
        }
    }

    @Override // X.AbstractC1062120ddX
    public final void LIZJ(IBDXBridgeContext bridgeContext, final InterfaceC1062090ddU params, CompletionBlock<Object> callback) {
        User user;
        String uid;
        long jLIZ;
        CommentStruct adCommentStruct;
        String strJoinToString$default;
        InterfaceC1062180ddd inputConfig;
        boolean zBooleanValue;
        List<String> longPressPanel;
        String strJoinToString$default2;
        Aweme awemeLIZIZ;
        User userLIZIZ;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            return;
        }
        Map<String, Object> awemeInfo = params.getCommentGroupData().getAwemeInfo();
        List<ImageModel> mutableList = null;
        if (awemeInfo != null) {
            JSONObject jSONObject = new JSONObject(awemeInfo);
            try {
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntAdapter());
                aweme = (Aweme) GsonProtectorUtils.fromJson(gsonBuilder.create(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), Aweme.class);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.jsb.com4.pro13.abs29", "tra2taw", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                e.getMessage();
                aweme = null;
            }
            this.LJ = aweme;
        }
        if (Intrinsics.areEqual(params.getServiceID().toString(), "0")) {
            this.LIZIZ = C1050820dLJ.LIZ(this.LJ);
        } else {
            JSONObject jSONObject2 = new JSONObject(params.getCommentGroupData().getAuthor());
            try {
                GsonBuilder gsonBuilder2 = new GsonBuilder();
                gsonBuilder2.registerTypeAdapter(Integer.TYPE, new IntAdapter());
                user = (User) GsonProtectorUtils.fromJson(gsonBuilder2.create(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), User.class);
            } catch (JsonSyntaxException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hu.jsb.com4.pro13.abs29", "tra2taut2", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                e2.getMessage();
                user = null;
            }
            this.LIZJ = user;
            C1061580dcf c1061580dcf = new C1061580dcf(params.getTrackParams().getGroupID(), params.getCommentGroupData().getCommentCountTotal().longValue(), this.LIZJ, this.LJ);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLJ();
            C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
            Intrinsics.checkNotNull(ownerActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c1048150dH0.LIZJ((ComponentActivity) ownerActivity, new AObjectS162S0100000_24(c1061580dcf, 2));
            CommentRoot<?> commentRoot = new CommentRoot<>(c1061580dcf.LIZ, params.getServiceID().toString());
            commentRoot.setGroupData(c1061580dcf);
            commentRoot.setGroupDataAccessor(new C1061870dd8(c1061580dcf));
            commentRoot.LJ = new InterfaceC1049890dJo() { // from class: X.0dda
                @Override // X.InterfaceC1049890dJo
                public final String LIZIZ() {
                    return "";
                }

                @Override // X.InterfaceC1049890dJo
                public final Integer getChannelID() {
                    return null;
                }

                @Override // X.InterfaceC1049890dJo
                public final Map<String, String> getExtraParam() {
                    return null;
                }

                @Override // X.InterfaceC1049890dJo
                public final String LIZ() {
                    return params.getCommentGroupData().getItemID();
                }

                @Override // X.InterfaceC1049890dJo
                public final String getChannelObjID() {
                    Object obj;
                    Map<String, Object> businessParams = params.getBusinessParams();
                    if (businessParams != null) {
                        obj = businessParams.get("channelObjID");
                    } else {
                        obj = null;
                    }
                    if (!(obj instanceof String)) {
                        return null;
                    }
                    return (String) obj;
                }
            };
            this.LIZIZ = commentRoot;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(params.getCommentGroupData().getItemID(), params.getTrackParams().getEnterFrom(), -1, CommentListScene.HYBRID);
        CommentRoot<?> commentRoot2 = this.LIZIZ;
        if (commentRoot2 != null && (userLIZIZ = commentRoot2.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        videoCommentPageParam.setAuthorUid(uid);
        CommentRoot<?> commentRoot3 = this.LIZIZ;
        if (commentRoot3 != null) {
            jLIZ = CommentRoot.LIZ(commentRoot3);
        } else {
            jLIZ = 0;
        }
        videoCommentPageParam.setCommentCount(jLIZ);
        CommentRoot<?> commentRoot4 = this.LIZIZ;
        if (commentRoot4 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot4)) != null) {
            adCommentStruct = AwemeRawAdExtensions.getAdCommentStruct(awemeLIZIZ);
        } else {
            adCommentStruct = null;
        }
        videoCommentPageParam.setAdCommentStruct(adCommentStruct);
        videoCommentPageParam.setEnableComment(true);
        List<String> insertCommentIDs = params.getInsertCommentIDs();
        if (insertCommentIDs != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(insertCommentIDs, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        if (strJoinToString$default != null && strJoinToString$default.length() != 0) {
            List<String> insertCommentIDs2 = params.getInsertCommentIDs();
            if (insertCommentIDs2 != null) {
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(insertCommentIDs2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default2 = null;
            }
            videoCommentPageParam.setInsertCids(strJoinToString$default2, videoCommentPageParam.getShowReplyWithInsert(), videoCommentPageParam.isForceOpenReply());
        }
        InterfaceC1062140ddZ configItem = params.getConfigItem();
        if (configItem != null && configItem.getLongPressPanel() != null) {
            videoCommentPageParam.setLongPanelStrategy("custom");
            InterfaceC1062140ddZ configItem2 = params.getConfigItem();
            if (configItem2 != null) {
                longPressPanel = configItem2.getLongPressPanel();
            } else {
                longPressPanel = null;
            }
            videoCommentPageParam.setCustomLongPanelConfig(longPressPanel);
        } else if (Intrinsics.areEqual((Object) params.getGeneralCommentScene(), (Object) 1)) {
            videoCommentPageParam.setLongPanelStrategy("noaweme");
        }
        videoCommentPageParam.setEnterMethod(params.getTrackParams().getEnterMethod());
        InterfaceC1062140ddZ configItem3 = params.getConfigItem();
        if (configItem3 != null && (inputConfig = configItem3.getInputConfig()) != null) {
            Boolean needForcedShowKeyboard = inputConfig.getNeedForcedShowKeyboard();
            if (needForcedShowKeyboard != null) {
                zBooleanValue = needForcedShowKeyboard.booleanValue();
            } else {
                zBooleanValue = false;
            }
            videoCommentPageParam.setForceOpenReply(zBooleanValue);
            InputContent inputContent = new InputContent();
            List<String> defaultImageList = inputConfig.getDefaultImageList();
            if (defaultImageList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : defaultImageList) {
                    if (StringExtKt.isNotNullOrEmpty((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    ImageModel imageModel = new ImageModel();
                    imageModel.setFormat(FileAdapterUtils.LJIILIIL(str, false));
                    imageModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(str));
                    arrayList2.add(imageModel);
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            }
            inputContent.LJFF(mutableList);
            videoCommentPageParam.setDefaultInputContent(inputContent);
        }
        Map<String, Object> businessParams = params.getBusinessParams();
        if (businessParams != null) {
            videoCommentPageParam.getExtra().put("businessParams", businessParams);
        }
        videoCommentPageParam.setExternalAbility(new DefaultHunterExternalImp(params));
        this.LIZ = videoCommentPageParam;
    }
}
