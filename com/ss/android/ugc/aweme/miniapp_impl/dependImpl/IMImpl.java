package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import X.C0LIX;
import X.C0LKA;
import X.C1081320e8V;
import X.C1082710eAk;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.share.model.IMGameSharePackage;
import com.ss.android.ugc.aweme.im.service.share.model.IMGameSharePackageBuilder;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.ContactShareHelper;
import com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroAppSharePackage;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class IMImpl implements IIMDepend {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(220));

    public static final class a {
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend
    public final String getSkinMode() {
        if (TiktokSkinHelper.isNightMode()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    /* loaded from: classes54.dex */
    public static final class b implements IImContactService.ILoadCallback {
        public final /* synthetic */ Function1<List<? extends Object>, Unit> LIZ;
        public final /* synthetic */ Function1<Throwable, Unit> LIZIZ;

        @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
        public final void onLoadError(Throwable t2) {
            Intrinsics.checkNotNullParameter(t2, "t");
            this.LIZIZ.invoke(t2);
        }

        @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
        public final void onLoadSuccess(List<IMContact> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.LIZ.invoke(list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super List<? extends Object>, Unit> function1, Function1<? super Throwable, Unit> function12) {
            this.LIZ = function1;
            this.LIZIZ = function12;
        }
    }

    /* loaded from: classes30.dex */
    public static final class d<T> implements Callback {
        public final /* synthetic */ OnMicroShareEventListener LIZ;
        public final /* synthetic */ List<IMContact> LIZIZ;

        public d(OnMicroShareEventListener onMicroShareEventListener, List<IMContact> list) {
            this.LIZ = onMicroShareEventListener;
            this.LIZIZ = list;
        }

        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
        public final void run(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                OnMicroShareEventListener onMicroShareEventListener = this.LIZ;
                ContactShareHelper contactShareHelper = ContactShareHelper.INSTANCE;
                List<IMContact> list = this.LIZIZ;
                contactShareHelper.getClass();
                onMicroShareEventListener.onSuccess(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(ContactShareHelper.LIZ(list)));
                return;
            }
            this.LIZ.onFail("");
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend
    public final void loadRecentContact(Function1<? super List<? extends Object>, Unit> onSuccess, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        C1082710eAk c1082710eAk = new C1082710eAk();
        c1082710eAk.LIZLLL = "miniapp";
        ((IIMService) this.LIZ.getValue()).getContactService().LJJJZ(c1082710eAk, new b(onSuccess, onError));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend
    public final void sendImGameInvite(JSONObject params, IIMDepend.ImSendMessageCallBack imSendMessageCallBack, String str) {
        IMUser user;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString9 = params.optString("conversation_id");
        String str2 = "";
        if (StringUtilsKt.isNonNullOrEmpty(strOptString9)) {
            IMConversation iMConversation = new IMConversation();
            iMConversation.setConversationId(strOptString9);
            user = iMConversation;
        } else {
            IExternalContactService contactService = ((IIMService) this.LIZ.getValue()).getContactService();
            String strOptString10 = params.optString("secUid");
            if (strOptString10 == null) {
                strOptString10 = "";
            }
            user = contactService.getUser("", strOptString10, "third_app_from_open_platform", true);
        }
        int iIntValue = 0;
        if (user == null) {
            BdpLogger.e("IMImpl", "imContact is null");
            if (imSendMessageCallBack != null) {
                IIMDepend.IMResponse iMResponse = new IIMDepend.IMResponse();
                iMResponse.setCode(-1);
                imSendMessageCallBack.onSendMessage(iMResponse);
                return;
            }
            return;
        }
        String strOptString11 = params.optString("schema");
        String strOptString12 = params.optString("gameName");
        String coverUrl = params.optString("coverUrl");
        String strOptString13 = params.optString("linkId");
        int iOptInt = params.optInt("share_version");
        String strOptString14 = params.optString("im_card_data");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("share_extra");
        IMGameSharePackageBuilder iMGameSharePackageBuilder = new IMGameSharePackageBuilder();
        Integer num = 6931;
        if (num != null) {
            iIntValue = num.intValue();
        }
        iMGameSharePackageBuilder.LJIIIZ(iIntValue, "game_id");
        if (strOptString12 == null) {
            strOptString12 = "";
        }
        iMGameSharePackageBuilder.LIZJ("game_name", strOptString12);
        iMGameSharePackageBuilder.LJIIL = 1;
        iMGameSharePackageBuilder.LJIIIZ(1, "invite_share_from");
        iMGameSharePackageBuilder.LJIIIZ(iOptInt, "invite_share_protocol");
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("title_hint")) == null) {
            strOptString = "";
        }
        iMGameSharePackageBuilder.LIZJ = strOptString;
        Intrinsics.checkNotNull(coverUrl);
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        iMGameSharePackageBuilder.LJ = coverUrl;
        if (strOptString11 == null) {
            strOptString11 = "";
        }
        iMGameSharePackageBuilder.LIZJ("scheme", strOptString11);
        if (strOptString13 == null) {
            strOptString13 = "";
        }
        iMGameSharePackageBuilder.LIZJ("link_id", strOptString13);
        if (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("user_tag")) == null) {
            strOptString2 = "";
        }
        iMGameSharePackageBuilder.LJIIJJI("user_tag", strOptString2);
        if (jSONObjectOptJSONObject == null || (strOptString3 = jSONObjectOptJSONObject.optString("user_name")) == null) {
            strOptString3 = "";
        }
        iMGameSharePackageBuilder.LJIIJJI("user_name", strOptString3);
        if (jSONObjectOptJSONObject == null || (strOptString4 = jSONObjectOptJSONObject.optString("user_rank")) == null) {
            strOptString4 = "";
        }
        iMGameSharePackageBuilder.LJIIJJI("user_rank", strOptString4);
        if (jSONObjectOptJSONObject == null || (strOptString5 = jSONObjectOptJSONObject.optString("room_info")) == null) {
            strOptString5 = "";
        }
        iMGameSharePackageBuilder.LJIIJJI("room_info", strOptString5);
        if (jSONObjectOptJSONObject == null || (strOptString6 = jSONObjectOptJSONObject.optString("title_hint")) == null) {
            strOptString6 = "";
        }
        iMGameSharePackageBuilder.LJIIJJI("title_hint", strOptString6);
        if (jSONObjectOptJSONObject == null || (strOptString7 = jSONObjectOptJSONObject.optString("download_title_hint")) == null) {
            strOptString7 = "";
        }
        iMGameSharePackageBuilder.LJIIJJI("download_title_hint", strOptString7);
        if (jSONObjectOptJSONObject != null && (strOptString8 = jSONObjectOptJSONObject.optString("room_type")) != null) {
            str2 = strOptString8;
        }
        iMGameSharePackageBuilder.LJIIJJI("room_type", str2);
        IMGameSharePackage iMGameSharePackageLJIIIIZZ = iMGameSharePackageBuilder.LJIIIIZZ();
        if (strOptString14 != null) {
            try {
                if (strOptString14.length() != 0) {
                    IOpenplatformService iOpenplatformServiceLJJIII = OpenPlatformServiceImpl.LJJIII();
                    C0LKA c0lka = new C0LKA();
                    c0lka.LIZLLL = 1002;
                    c0lka.LIZIZ = strOptString14;
                    iOpenplatformServiceLJJIII.LJI(null, c0lka, new c(user, iMGameSharePackageLJIIIIZZ, imSendMessageCallBack));
                    return;
                }
            } catch (OfgException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.imi7", "senimgainv3", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendImGameInvite:IIMService#shareSingleMsg occurred ofg exception! err=");
                sb.append(e);
                BdpLogger.i("IMImpl", StringBuilderCache.release(sb));
                return;
            }
        }
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJJIJ(BdpBaseApp.getApplication(), user, iMGameSharePackageLJIIIIZZ, new g(imSendMessageCallBack));
    }

    public static final class c implements C0LIX {
        public final /* synthetic */ IMContact LIZIZ;
        public final /* synthetic */ SharePackage LIZJ;
        public final /* synthetic */ IIMDepend.ImSendMessageCallBack LIZLLL;

        public c(IMContact iMContact, IMGameSharePackage iMGameSharePackage, IIMDepend.ImSendMessageCallBack imSendMessageCallBack) {
            this.LIZIZ = iMContact;
            this.LIZJ = iMGameSharePackage;
            this.LIZLLL = imSendMessageCallBack;
        }

        @Override // X.C0LIX
        public final void onResult(boolean z, int i, String str, JSONObject jSONObject) throws JSONException {
            if (i == 0 && jSONObject != null) {
                Object objOptString = jSONObject.optString("msg_type");
                String strOptString = jSONObject.optString("msg_content");
                if (strOptString != null) {
                    Bundle extras = this.LIZJ.getExtras();
                    JSONObject jSONObject2 = new JSONObject();
                    if (objOptString == null) {
                        objOptString = 110;
                    }
                    jSONObject2.put("msgType", objOptString);
                    jSONObject2.put("msgContent", new JSONObject(strOptString));
                    extras.putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                }
            }
            IMImpl iMImpl = IMImpl.this;
            IMContact iMContact = this.LIZIZ;
            SharePackage sharePackage = this.LIZJ;
            IIMDepend.ImSendMessageCallBack imSendMessageCallBack = this.LIZLLL;
            iMImpl.getClass();
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJJIJ(BdpBaseApp.getApplication(), iMContact, sharePackage, new g(imSendMessageCallBack));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend
    public final void showImSnackBar(Context context, List<? extends Object> contacts, ITipParams iTipParams, Bundle bundle, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        ((IIMService) this.LIZ.getValue()).getShareService().LJJLJ(context, CollectionsKt___CollectionsJvmKt.filterIsInstance(contacts, IMContact.class), iTipParams, bundle, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend
    public final void joinGroup(boolean z, String clientKey, String openId, String groupId, boolean z2, final Function3<? super Integer, ? super String, ? super String, Unit> callBack) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        OpenPlatformServiceImpl.LJJIII().joinGroup(z, clientKey, openId, groupId, z2, new Function3<Integer, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.IMImpl.joinGroup.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, String str2) {
                callBack.invoke(num, str, str2);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend
    public final void sendImMessage(int i, String str, String str2, int i2, String str3, Map<String, String> map, IIMDepend.ImSendMessageCallBack imSendMessageCallBack) {
        ((IIMService) this.LIZ.getValue()).getMessageService().LJFF(i, str, str2, i2, str3, map, new ALambdaS926S0100000_42(imSendMessageCallBack, 318));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend
    public final void sendImMessage(Activity activity, String msg, String enterFrom, List<? extends Object> contactData, GlobalMicroAppParams.MicroShareInfo shareContent, ITipParams iTipParams, OnMicroShareEventListener callBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(contactData, "contactData");
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ShareDependService.LIZ.getClass();
        MicroAppSharePackage microAppSharePackageLJIILJJIL = C1081320e8V.LIZ().LJIILJJIL(shareContent);
        microAppSharePackageLJIILJJIL.getExtras().putString("enter_from", enterFrom);
        ArrayList arrayList = new ArrayList();
        for (Object obj : contactData) {
            if (obj instanceof IMContact) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        ((IIMService) this.LIZ.getValue()).getShareService().LLI(activity, new d(callBack, mutableList), null, iTipParams, microAppSharePackageLJIILJJIL, msg, mutableList);
    }
}
