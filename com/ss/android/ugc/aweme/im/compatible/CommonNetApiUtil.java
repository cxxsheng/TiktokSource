package com.ss.android.ugc.aweme.im.compatible;

import X.C0FQE;
import X.C0MH5;
import X.C0MH8;
import X.C1008460cEz;
import X.C1723450uqC;
import X.C407280FrH;
import X.InterfaceC1839040xqd;
import X.InterfaceC581420MkT;
import Y.AContinuationS681S0100000_36;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.ShootTogetherResponse;
import com.ss.android.ugc.aweme.im.abtest.IMFeedChangeApi;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoResponse;
import com.ss.android.ugc.aweme.im.business.huolongguo.EnumTaskType;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApi;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupApplyTrackFix2Setting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupTokenMigrateSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgPrepareRes;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PrepareMergeMsgCardContentRequest;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.model.GroupShareInfo;
import com.ss.android.ugc.aweme.im.sdk.model.UserInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import retrofit2.http.Body;

/* loaded from: classes31.dex */
public class CommonNetApiUtil {
    public static final CommonNetApi LIZ = (CommonNetApi) PlatformAbility.LIZIZ.getNetwork().LIZ(CommonNetApi.class, Constants.LIZ);

    public static Observable<ImBanInfoResponse> LIZLLL() {
        return LIZ.getImBanInfo((String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil.6
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second);
    }

    public static Observable<MergeMsgPrepareRes> prepareMergeMsgCardContent(@Body PrepareMergeMsgCardContentRequest prepareMergeMsgCardContentRequest) {
        return LIZ.prepareMergeMsgCardContent(prepareMergeMsgCardContentRequest);
    }

    public static Observable<Schema> LJ(String str) {
        return LIZ.getUrlSchema(str, String.valueOf(16)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread());
    }

    public static UserInfo LIZIZ(List list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append("\"");
            sb.append((String) list.get(i));
            sb.append("\"");
            if (i != list.size() - 1) {
                sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        sb.append("]");
        try {
            return LIZ.fetchUserInfoListenable(sb.toString(), true, PlatformAbility.LIZIZ.getContact().LIZ() ? 1 : 0).get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.com46", "fetusi", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("fetch user info exception " + e.toString());
            return null;
        }
    }

    public static Observable LJIIIIZZ(int i, long j, List list) {
        return LIZ.upsertSettingsExt(new C407280FrH(Long.valueOf(j), Integer.valueOf(i), list));
    }

    public static void LJI(String str, int i, final InterfaceC581420MkT interfaceC581420MkT) throws Throwable {
        Single.fromObservable(LIZ.setItem(str, i)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0MkU
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                interfaceC581420MkT.onSuccess();
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                String message;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set push setting item failed: ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = "";
                }
                sb.append(message);
                IMLog.e("ImApiUtil", StringBuilderCache.release(sb));
                interfaceC581420MkT.onFailed(new Exception(th));
            }
        });
    }

    public static Observable LJFF(String str, String str2, Set set) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(TextUtils.join(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP, set));
        sb.append("]");
        String strRelease2 = StringBuilderCache.release(sb);
        if (str != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[");
            sb2.append(str);
            sb2.append("]");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[");
        sb3.append(TextUtils.join(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP, set));
        sb3.append("]");
        String strRelease3 = StringBuilderCache.release(sb3);
        if (((Boolean) IMFeedChangeApi.LIZ.getValue()).booleanValue()) {
            return LIZ.queryBatchAwemeNew(strRelease2, "chat", 3, strRelease, str2, strRelease3, null, "");
        }
        return LIZ.queryBatchAweme(strRelease2, "chat", 3, strRelease, str2, strRelease3, null, "");
    }

    public static void LJII(final C0MH5 c0mh5, final C0MH8 c0mh8, Observer<ShootTogetherResponse> observer) {
        if (c0mh5.LIZLLL()) {
            observer.onError(new Throwable("参数错误"));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("参数错误");
            sb.append(c0mh5);
            ShootTogetherHelper.LJIILL(StringBuilderCache.release(sb));
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final long serverTime = PlatformAbility.LIZIZ.getGold().getServerTime();
        LIZ.shootTogether(c0mh5).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new Consumer() { // from class: X.0MH9
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                Conversation conversationLJI;
                String json;
                C0MH5 c0mh52 = c0mh5;
                long j = serverTime;
                C0MH8 c0mh82 = c0mh8;
                long j2 = jCurrentTimeMillis;
                ShootTogetherResponse shootTogetherResponse = (ShootTogetherResponse) obj;
                CommonNetApi commonNetApi = CommonNetApiUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Shoot together successful: ");
                sb2.append(c0mh52);
                ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb2));
                C0MHA c0mhaLJJLIIIJLLLLLLLZ = shootTogetherResponse.LJJLIIIJLLLLLLLZ();
                if (c0mhaLJJLIIIJLLLLLLLZ != null) {
                    c0mhaLJJLIIIJLLLLLLLZ.LIZJ = Long.valueOf(j);
                }
                if (c0mh82 != null) {
                    c0mh82.LIZ(new C404710Fn8(System.currentTimeMillis() - j2, null, null, true));
                }
                EventBusWrapper.post(new Object(c0mh52.LIZIZ(), Long.valueOf(EnumTaskType.MergePhoto.getTaskType())) { // from class: X.07yq
                    public final long LIZ;
                    public final Long LIZIZ;

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (!(obj2 instanceof C2081307yq)) {
                            return false;
                        }
                        C2081307yq c2081307yq = (C2081307yq) obj2;
                        return this.LIZ == c2081307yq.LIZ && Intrinsics.areEqual(this.LIZIZ, c2081307yq.LIZIZ);
                    }

                    public final int hashCode() {
                        long j3 = this.LIZ;
                        int i = ((int) (j3 ^ (j3 >>> 32))) * 31;
                        Long l = this.LIZIZ;
                        return i + (l == null ? 0 : l.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("GroupTaskFinishEvent(conversationShortId=");
                        sb3.append(this.LIZ);
                        sb3.append(", taskType=");
                        sb3.append(this.LIZIZ);
                        sb3.append(')');
                        return StringBuilderCache.release(sb3);
                    }

                    {
                        this.LIZ = j;
                        this.LIZIZ = l;
                    }
                });
                long jLIZIZ = c0mh52.LIZIZ();
                Long lLJJLIIIJLJLI = shootTogetherResponse.LJJLIIIJLJLI();
                if (lLJJLIIIJLJLI != null && (conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(jLIZIZ))) != null) {
                    List<Long> shootTogetherMsgIds = conversationLJI.getShootTogetherMsgIds();
                    if (shootTogetherMsgIds == null) {
                        shootTogetherMsgIds = new ArrayList<>();
                    }
                    if (!shootTogetherMsgIds.contains(lLJJLIIIJLJLI)) {
                        shootTogetherMsgIds.add(lLJJLIIIJLJLI);
                    }
                    conversationLJI.setShootTogetherMsgIds(shootTogetherMsgIds);
                    try {
                        json = GsonUtil.getGson().toJson(shootTogetherMsgIds);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ut.sho60", "asho4togext1", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                        json = "";
                    }
                    Intrinsics.checkNotNull(json);
                    ConversationExtKt.LLLII(conversationLJI, "im_my_mix_photo_messageIDs", json, true);
                    IMLog.LIZ("msg id ext add: " + lLJJLIIIJLJLI);
                }
            }
        }).doOnError(new Consumer() { // from class: X.0MH7
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                String errorMsg;
                Long lValueOf;
                C0MH5 c0mh52 = c0mh5;
                C0MH8 c0mh82 = c0mh8;
                long j = jCurrentTimeMillis;
                Throwable th = (Throwable) obj;
                CommonNetApi commonNetApi = CommonNetApiUtil.LIZ;
                if (th instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) th;
                    if (apiServerException.getErrorCode() == 1010) {
                        long jLIZIZ = c0mh52.LIZIZ();
                        Long lLIZJ = c0mh52.LIZJ();
                        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
                        if (lLIZJ != null) {
                            C1745320vPT.LIZ().LJFF(lLIZJ.longValue(), C1723450uqC.LIZ().LJI(Long.valueOf(jLIZIZ)), new IRequestListener<Message>() { // from class: X.0K4Y
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(Message message) {
                                    Message message2 = message;
                                    if (message2 != null) {
                                        message2.addLocalExt("shoot_together_msg_expire", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                    }
                    lValueOf = Long.valueOf(apiServerException.getErrorCode());
                    errorMsg = apiServerException.getErrorMsg();
                } else {
                    errorMsg = null;
                    lValueOf = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Shoot together failed: ");
                sb2.append(lValueOf);
                sb2.append(" : ");
                sb2.append(errorMsg);
                sb2.append(" : ");
                sb2.append(c0mh52);
                ShootTogetherHelper.LJIILL(StringBuilderCache.release(sb2));
                if (c0mh82 != null) {
                    c0mh82.LIZ(new C404710Fn8(System.currentTimeMillis() - j, errorMsg, lValueOf, false));
                }
            }
        }).subscribe(observer);
    }

    public static void LIZJ(Context context, String conversationId, Continuation continuation) {
        String str;
        if (((Number) IMGroupTokenMigrateSetting.LIZ.getValue()).intValue() != 0) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            ArrayList arrayList = new ArrayList();
            if (conversationLJII != null && conversationLJII.getCoreInfo() != null && conversationLJII.getCoreInfo().getName() != null) {
                arrayList.add(conversationLJII.getCoreInfo().getName());
            }
            JSONObject jSONObject = new JSONObject();
            InterfaceC1839040xqd reflow = PlatformAbility.LIZIZ.getReflow();
            if (IMGroupApplyTrackFix2Setting.LIZ()) {
                str = "token";
            } else {
                str = "ug_command";
            }
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            String string = Uri.parse("aweme://im/group_invite_dialog").buildUpon().appendQueryParameter("cid", conversationId).appendQueryParameter("sec_uid", C0FQE.LIZIZ().getSecUid()).appendQueryParameter("secret_type", String.valueOf(34)).appendQueryParameter("source_type", String.valueOf(35)).appendQueryParameter("enter_from", str).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            reflow.LIZJ(context, arrayList, string, conversationId, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new AContinuationS681S0100000_36(continuation, 4));
            return;
        }
        LIZ.getGroupShareInfo(12, 2, conversationId).continueWith((Continuation<GroupShareInfo, TContinuationResult>) continuation, Task.UI_THREAD_EXECUTOR);
    }

    public static void LIZ(TransmitHandler transmitHandler, final CharSequence charSequence, final String str, final int i, int i2) {
        C1008460cEz.LIZIZ().LIZ(transmitHandler, new Callable() { // from class: X.0v5K
            public final /* synthetic */ int d = 0;
            public final /* synthetic */ String e = "";

            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    return PlatformAbility.LIZIZ.getAwemeUser().LJFF(i, this.d, charSequence.toString(), str, this.e);
                } catch (ExecutionException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.CommonNetApiUtil$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                    throw C1292670jdO.LIZ(e);
                }
            }
        }, i2);
    }
}
