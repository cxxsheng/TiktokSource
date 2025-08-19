package com.ss.android.ugc.aweme.im.sdk.common;

import X.C1726060uuP;
import X.C1745020vOz;
import X.C1750380vXd;
import X.C1831510xeU;
import X.C1832550xgA;
import X.C1866710yZG;
import X.C398500Fd7;
import X.C559630LqQ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSchemaLandingPageSpecialSetting2;
import com.ss.android.ugc.aweme.im.sdk.common.ImSchemaRedirectAction;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.interestgroup.activity.LoadingActivity;
import com.ss.android.ugc.aweme.im.sdk.group.interestgroup.view.LoadingPopWindow;
import com.ss.android.ugc.aweme.im.sdk.group.model.GetJumpResourceRequestBody;
import com.ss.android.ugc.aweme.im.sdk.group.model.GetJumpResourceResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class ImSchemaRedirectAction implements IRouteAction {
    public static final C1832550xgA Companion = new Object() { // from class: X.0xgA
    };
    public Long mRuleType;
    public Long mSource;
    public Long mTargetType;
    public String mTranfersDirectly;
    public final Lazy validTargetTypes$delegate = LazyKt__LazyJVMKt.lazy((ImSchemaRedirectAction$validTargetTypes$2) new Function0<HashSet<Long>>() { // from class: com.ss.android.ugc.aweme.im.sdk.common.ImSchemaRedirectAction$validTargetTypes$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashSet<Long> invoke() {
            HashSet<Long> hashSet = new HashSet<>();
            hashSet.add(1L);
            hashSet.add(2L);
            hashSet.add(3L);
            hashSet.add(4L);
            hashSet.add(5L);
            hashSet.add(6L);
            hashSet.add(7L);
            hashSet.add(8L);
            hashSet.add(9L);
            hashSet.add(10L);
            return hashSet;
        }
    });

    public final Long getMRuleType() {
        return this.mRuleType;
    }

    public final Long getMSource() {
        return this.mSource;
    }

    public final Long getMTargetType() {
        return this.mTargetType;
    }

    public final String getMTranfersDirectly() {
        return this.mTranfersDirectly;
    }

    public final HashSet<Long> getValidTargetTypes() {
        return (HashSet) this.validTargetTypes$delegate.getValue();
    }

    public final void setMRuleType(Long l) {
        this.mRuleType = l;
    }

    public final void setMSource(Long l) {
        this.mSource = l;
    }

    public final void setMTargetType(Long l) {
        this.mTargetType = l;
    }

    public final void setMTranfersDirectly(String str) {
        this.mTranfersDirectly = str;
    }

    private final Map<String, String> getRequestExt(Bundle bundle) {
        Set<String> setKeySet;
        String string;
        HashMap map = new HashMap();
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            for (String str : setKeySet) {
                if (!Intrinsics.areEqual(str, "type") && !Intrinsics.areEqual(str, "source") && !Intrinsics.areEqual(str, "rule") && !Intrinsics.areEqual(str, "transfer_with_loading_page") && (string = bundle.getString(str)) != null) {
                    map.put(str, string);
                }
            }
        }
        return map;
    }

    private final long checkValid(Bundle bundle) {
        Long longOrNull;
        Long longOrNull2;
        Long l;
        if (bundle == null) {
            return 2L;
        }
        String string = bundle.getString("type");
        Long longOrNull3 = null;
        if (string != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string);
        } else {
            longOrNull = null;
        }
        this.mTargetType = longOrNull;
        String string2 = bundle.getString("rule");
        if (string2 != null) {
            longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(string2);
        } else {
            longOrNull2 = null;
        }
        this.mRuleType = longOrNull2;
        String string3 = bundle.getString("source");
        if (string3 != null) {
            longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(string3);
        }
        this.mSource = longOrNull3;
        this.mTranfersDirectly = bundle.getString("transfer_with_loading_page");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("targetType:");
        sb.append(this.mTargetType);
        sb.append(", ruleTYpe: ");
        sb.append(this.mRuleType);
        sb.append(", source: ");
        sb.append(this.mSource);
        IMLog.i(StringBuilderCache.release(sb));
        Long l2 = this.mTargetType;
        if (l2 == null || l2.longValue() < 0 || (l = this.mRuleType) == null || l.longValue() < 0 || this.mSource == null) {
            return 2L;
        }
        if (CollectionsKt___CollectionsKt.contains(getValidTargetTypes(), this.mTargetType)) {
            return 0L;
        }
        return 1L;
    }

    private final void requestRedirectSchema(final Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        GetJumpResourceRequestBody getJumpResourceRequestBody = new GetJumpResourceRequestBody();
        getJumpResourceRequestBody.setJumpTargetType(this.mTargetType);
        getJumpResourceRequestBody.setSource(this.mSource);
        getJumpResourceRequestBody.setConvRuleType(this.mRuleType);
        getJumpResourceRequestBody.setExt(getRequestExt(bundle));
        C1831510xeU.LIZJ(C1750380vXd.LIZ.platformResourceJumpGet(getJumpResourceRequestBody), new ApiObserver<GetJumpResourceResponse>(context, this) { // from class: X.0xg7
            public final /* synthetic */ Context d;
            public final /* synthetic */ ImSchemaRedirectAction e;

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) throws Resources.NotFoundException {
                ApiServerException apiServerException;
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                String errorMsg = null;
                if ((e instanceof ApiServerException) && (apiServerException = (ApiServerException) e) != null) {
                    errorMsg = apiServerException.getErrorMsg();
                }
                this.e.onError(this.d, errorMsg);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(GetJumpResourceResponse getJumpResourceResponse) throws Resources.NotFoundException {
                String strLJJLIIIJLLLLLLLZ;
                String strRemove;
                GetJumpResourceResponse getJumpResourceResponse2 = getJumpResourceResponse;
                String str = null;
                if (getJumpResourceResponse2 != null && (strLJJLIIIJLLLLLLLZ = getJumpResourceResponse2.LJJLIIIJLLLLLLLZ()) != null && strLJJLIIIJLLLLLLLZ.length() != 0) {
                    String strLJJLIIIJLLLLLLLZ2 = getJumpResourceResponse2.LJJLIIIJLLLLLLLZ();
                    Map<String, String> mapLJJLIIIJLJLI = getJumpResourceResponse2.LJJLIIIJLJLI();
                    if (mapLJJLIIIJLJLI != null) {
                        strRemove = mapLJJLIIIJLJLI.remove("conversation_id");
                    } else {
                        strRemove = null;
                    }
                    Map<String, String> mapLJJLIIIJLJLI2 = getJumpResourceResponse2.LJJLIIIJLJLI();
                    ImSchemaRedirectAction imSchemaRedirectAction = this.e;
                    Intrinsics.checkNotNull(strLJJLIIIJLLLLLLLZ2);
                    final String strAppendParam = imSchemaRedirectAction.appendParam(strLJJLIIIJLLLLLLLZ2, mapLJJLIIIJLJLI2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("schema is ");
                    sb.append(strAppendParam);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (strRemove != null && strRemove.length() != 0) {
                        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                        final ImSchemaRedirectAction imSchemaRedirectAction2 = this.e;
                        final Context context2 = this.d;
                        c20433414qfLIZ.LJIIIIZZ(strRemove, new IRequestListener<Conversation>() { // from class: X.0xg8
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) throws Resources.NotFoundException {
                                imSchemaRedirectAction2.onError(context2, null);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation) {
                                imSchemaRedirectAction2.onDataReady(strAppendParam, context2, conversation);
                            }
                        });
                        return;
                    }
                    this.e.onDataReady(strAppendParam, this.d, null);
                    return;
                }
                ImSchemaRedirectAction imSchemaRedirectAction3 = this.e;
                Context context3 = this.d;
                if (getJumpResourceResponse2 != null) {
                    str = getJumpResourceResponse2.status_msg;
                }
                imSchemaRedirectAction3.onError(context3, str);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                FragmentActivity fragmentActivity;
                this.d = context;
                this.e = this;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                super(fragmentActivity);
            }
        }, null);
    }

    public final void onError(Context context, String str) throws Resources.NotFoundException {
        Resources resources;
        FragmentActivity fragmentActivity;
        String str2 = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            Lazy<WeakHashMap<Activity, LoadingPopWindow>> lazy = LoadingPopWindow.c;
            C398500Fd7.LIZ(fragmentActivity);
        }
        if (str == null || str.length() == 0) {
            if (context != null && (resources = context.getResources()) != null) {
                str = resources.getString(R.string.__res_0x7f1145f0);
                str2 = str;
            }
        } else {
            str2 = str;
        }
        C1745020vOz.LJIIIIZZ(context, str2, 0, 12);
    }

    private final void logRedirect(String str, Conversation conversation) {
        String str2;
        Uri uri;
        String queryParameter;
        String queryParameter2;
        String str3 = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        try {
            uri = Uri.parse(str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.com.ims14", "lred1", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            uri = null;
        }
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "aweme://im/group/BadMembersManagement", false, 2, (Object) null) && conversation != null) {
            if (uri == null || (queryParameter = uri.getQueryParameter("enter_from")) == null) {
                queryParameter = "";
            }
            if (uri != null && (queryParameter2 = uri.getQueryParameter("schema_link")) != null) {
                str3 = queryParameter2;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("group_type", ConversationExtKt.LJJJLZIJ(conversation));
            linkedHashMap.put("enter_from", queryParameter);
            linkedHashMap.put("schema_link", str3);
            C1866710yZG.LJFF("group_manage_member_click", linkedHashMap);
        }
    }

    public final String appendParam(String str, Map<String, String> map) {
        if (map == null) {
            return str;
        }
        String string = null;
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "//chatting/message", false, 2, (Object) null)) {
                builderBuildUpon.appendQueryParameter("version", "v2");
            }
            string = builderBuildUpon.build().toString();
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.com.ims14", "appar", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            return string;
        }
    }

    public final void onDataReady(String str, Context context, Conversation conversation) {
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            Lazy<WeakHashMap<Activity, LoadingPopWindow>> lazy = LoadingPopWindow.c;
            C398500Fd7.LIZ(fragmentActivity);
        }
        C1726060uuP.LIZJ(str, "custom_schema_redirect", "smart_router");
        logRedirect(str, conversation);
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) throws Resources.NotFoundException {
        boolean z;
        long jCheckValid = checkValid(bundle);
        FragmentActivity fragmentActivity = null;
        if (jCheckValid == 0) {
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            }
            if (IMSchemaLandingPageSpecialSetting2.LIZIZ && Intrinsics.areEqual(this.mTranfersDirectly, ProfileManager.VERSION)) {
                if (fragmentActivity != null) {
                    Intent intent = new Intent(fragmentActivity, (Class<?>) LoadingActivity.class);
                    intent.putExtra(MiPushMessage.KEY_EXTRA, bundle);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivity, intent);
                }
            } else {
                if (fragmentActivity != null) {
                    Lazy<WeakHashMap<Activity, LoadingPopWindow>> lazy = LoadingPopWindow.c;
                    C398500Fd7.LIZIZ(fragmentActivity);
                }
                requestRedirectSchema(context, bundle);
            }
            z = true;
        } else {
            if (jCheckValid == 1) {
                C1745020vOz.LJII(context, R.string.__res_0x7f114833, 0, 12);
            } else {
                onError(context, null);
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
