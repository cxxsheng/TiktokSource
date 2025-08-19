package com.ss.android.ugc.aweme.openplatform.share.share;

import X.AbstractC1628680sNL;
import X.C05YP;
import X.C0LEE;
import X.C0LFF;
import X.C0LGG;
import X.C0LGH;
import X.C0LGZ;
import X.C0LH2;
import X.C0LH9;
import X.C0LHD;
import X.C0LHO;
import X.C0LI7;
import X.C1630850sQq;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.C535900KtF;
import X.C543140LBt;
import X.C544450LGu;
import X.C544460LGv;
import X.C544470LGw;
import X.C544480LGx;
import X.C544490LGy;
import Y.ADListenerS426S0200000_12;
import Y.AFunctionS445S0100000_12;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.ShareCheck;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareException;
import com.ss.android.ugc.aweme.openplatform.share.ShareStage;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.opensdk.share.ui.DYShareResultPopDialog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.ALambdaS13S2400000_12;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* loaded from: classes5.dex */
public final class SharePipeline implements C0LHD {
    public static final /* synthetic */ int LJI = 0;
    public volatile boolean LIZ;
    public ShareContext LIZIZ;
    public C544450LGu LIZJ;
    public C544490LGy LIZLLL;
    public final C544460LGv LJ = new C544460LGv();
    public final C0LH2 LJFF = new C0LGZ() { // from class: X.0LH2
        @Override // X.C0LGZ, X.InterfaceC544500LGz
        public final void LIZJ(ShareDataWrapService wrapService) {
            Intrinsics.checkNotNullParameter(wrapService, "wrapService");
            this.LIZ.LJI(wrapService);
        }

        @Override // X.C0LGZ, X.InterfaceC544500LGz
        public final void LIZ(C0LFF shareData, String stageName) {
            Intrinsics.checkNotNullParameter(shareData, "shareData");
            Intrinsics.checkNotNullParameter(stageName, "stageName");
            this.LIZ.LJ.LIZ(shareData, stageName);
        }

        @Override // X.C0LGZ, X.InterfaceC544500LGz
        public final void LIZLLL(C0LFF shareData, String stageName, StageType type) {
            Intrinsics.checkNotNullParameter(shareData, "shareData");
            Intrinsics.checkNotNullParameter(stageName, "stageName");
            Intrinsics.checkNotNullParameter(type, "type");
            this.LIZ.LJ.LIZLLL(shareData, stageName, type);
        }
    };

    public final void LIZLLL(C0LGZ callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C544460LGv c544460LGv = this.LJ;
        c544460LGv.getClass();
        ((ArrayList) c544460LGv.LIZ).add(callback);
    }

    public final Flowable<C0LFF> LJFF(ShareDataWrapService shareDataWrapService) {
        Flowable<C0LFF> flowableLJIILL = Flowable.LJIL(shareDataWrapService).observeOn(AndroidSchedulers.mainThread()).LJIILL(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12(this, shareDataWrapService, 225), 28));
        Intrinsics.checkNotNullExpressionValue(flowableLJIILL, "flatMap(...)");
        return flowableLJIILL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0LGu, com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher$DraftDataCallback] */
    public final void LJI(ShareDataWrapService shareDataWrapService) {
        C535900KtF.LJ("SharePipeline", "onStartTool");
        Lazy<PublishCallbackManager> lazy = PublishCallbackManager.LIZIZ;
        PublishCallbackManager publishCallbackManagerLIZ = C0LH9.LIZ();
        String key = shareDataWrapService.LIZIZ.LIZLLL();
        publishCallbackManagerLIZ.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(this, "callback");
        publishCallbackManagerLIZ.LIZ.put(key, this);
        C543140LBt c543140LBt = shareDataWrapService.LIZIZ.LJJJJIZL;
        if (c543140LBt != null && c543140LBt.LIZ) {
            ?? r1 = new IDraftDataWatcher.DraftDataCallback() { // from class: X.0LGu
                @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
                public final void onDraftDelete(List<? extends AwemeDraft> draft, boolean z) {
                    Intrinsics.checkNotNullParameter(draft, "draft");
                }

                @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
                public final void onDraftUpdate(AwemeDraft draft) {
                    Intrinsics.checkNotNullParameter(draft, "draft");
                }

                @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
                public final void onDraftSave(AwemeDraft draft) {
                    String str;
                    Intrinsics.checkNotNullParameter(draft, "draft");
                    String strLJJIII = draft.LJJIII();
                    ShareContext shareContext = this.LIZ.LIZIZ;
                    Activity activity = null;
                    if (shareContext != null) {
                        str = shareContext.openShareLocalId;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(strLJJIII, str)) {
                        for (DraftSaveFrom draftSaveFrom : DraftSaveFrom.values()) {
                            if (draftSaveFrom.getUniqueCode() == draft.LJJIJIIJIL()) {
                                if (draftSaveFrom.isManual()) {
                                    C535900KtF.LJ("SharePipeline", "用户主动存草稿,手动触发存草稿回调");
                                    Activity[] activityStack = ActivityStack.getActivityStack();
                                    Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                                    int length = activityStack.length;
                                    int i = 0;
                                    while (true) {
                                        if (i >= length) {
                                            break;
                                        }
                                        Activity activity2 = activityStack[i];
                                        if (activity2 instanceof FragmentActivity) {
                                            ComponentActivity componentActivity = (ComponentActivity) activity2;
                                            if (!componentActivity.isFinishing() && componentActivity.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                                                activity = activity2;
                                                break;
                                            }
                                        }
                                        i++;
                                    }
                                    SharePipeline sharePipeline = this.LIZ;
                                    ShareContext shareContext2 = sharePipeline.LIZIZ;
                                    if (shareContext2 != null) {
                                        sharePipeline.LIZ(activity, new OpenShareResult(20015, "Users store shared content for draft or user accounts are not allowed to post videos", 1, shareContext2, C0LGH.LIZ(shareContext2.openShareExtra)));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            };
            shareDataWrapService.LIZ.draftService().getDataWatcher().registerListener(r1);
            this.LIZJ = r1;
        }
        this.LJ.LIZJ(shareDataWrapService);
    }

    @Override // X.C0LHD
    public final void LIZJ(Activity activity, OpenShareResult shareResult) {
        Intrinsics.checkNotNullParameter(shareResult, "shareResult");
        C535900KtF.LIZ("SharePipeline", "onToolCancel");
        this.LJ.LIZIZ(shareResult);
        LJII(activity, shareResult);
    }

    @Override // X.C0LHD
    public final void LIZ(Activity activity, OpenShareResult shareResult) {
        boolean z;
        Intrinsics.checkNotNullParameter(shareResult, "shareResult");
        C535900KtF.LIZ("SharePipeline", "onSaveDraft");
        this.LJ.LIZIZ(shareResult);
        int shareMobType = shareResult.LIZLLL.getShareMobType() & 61440;
        ShareContext shareContext = shareResult.LIZLLL;
        if (shareMobType != 8192 && shareMobType == 4096) {
            z = false;
        } else {
            z = true;
        }
        shareContext.mNeedShowDialog = z;
        String str = shareContext.mClientKey;
        if (str != null && str.length() != 0 && shareContext.mNeedShowDialog) {
            if (activity != null) {
                Companion.LIZIZ(activity, shareResult, new ALambdaS286S0300000_12(shareResult, this, activity, 24), new ALambdaS286S0300000_12(shareResult, this, activity, 25));
                return;
            } else {
                LJII(activity, shareResult);
                return;
            }
        }
        LJII(activity, shareResult);
    }

    public final void LJ(Activity activity, C0LFF shareData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        C544490LGy c544490LGy = this.LIZLLL;
        if (c544490LGy != null && c544490LGy.isDisposed()) {
            return;
        }
        C535900KtF.LJ("SharePipeline", "cancel");
        try {
            C544490LGy c544490LGy2 = this.LIZLLL;
            if (c544490LGy2 != null) {
                c544490LGy2.dispose();
            }
            ShareContext shareContextLJII = shareData.LJII();
            if (shareContextLJII == null) {
                shareContextLJII = new ShareContext(new Bundle());
            }
            LJIIIIZZ(activity, shareData, new OpenShareResult(20013, "Sharing canceled", 0, shareContextLJII, shareData.LJIL));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.sha.sha71", "can1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJII(Activity activity, OpenShareResult openShareResult) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAllShareFinish, share result=");
        sb.append(openShareResult);
        C535900KtF.LJ("SharePipeline", StringBuilderCache.release(sb));
        Lazy<PublishCallbackManager> lazy = PublishCallbackManager.LIZIZ;
        PublishCallbackManager publishCallbackManagerLIZ = C0LH9.LIZ();
        ShareContext shareContext = this.LIZIZ;
        if (shareContext == null || (str = shareContext.openShareLocalId) == null) {
            str = "";
        }
        publishCallbackManagerLIZ.getClass();
        publishCallbackManagerLIZ.LIZ.remove(str);
        C544450LGu c544450LGu = this.LIZJ;
        if (c544450LGu != null) {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS896S0100000_12(c544450LGu, 665));
        }
        if (this.LIZ) {
            C535900KtF.LIZJ("SharePipeline", "hasCallback", new Throwable("已经回调了，看下调用堆栈"));
        } else {
            this.LIZ = true;
            this.LJ.LJ(activity, openShareResult);
        }
    }

    public final void LJIIJ(C0LFF c0lff, boolean z, String str) {
        this.LJ.LJIIIZ(c0lff, z, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOpenStageFinish, media info=");
        sb.append(c0lff.LJ());
        C535900KtF.LJ("SharePipeline", StringBuilderCache.release(sb));
    }

    public final void LJIIIIZZ(Activity activity, C0LFF c0lff, OpenShareResult openShareResult) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOpenStageFail, share error_code=");
        sb.append(openShareResult.LIZ);
        sb.append(" msg=");
        sb.append(openShareResult.LIZIZ);
        C535900KtF.LJ("SharePipeline", StringBuilderCache.release(sb));
        this.LJ.LJFF(openShareResult);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c0lff.LJJIZ);
        sb2.append('|');
        String string = Arrays.toString(c0lff.LIZ().toArray(new String[0]));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        LJIIJ(c0lff, false, StringBuilderCache.release(sb2));
        LJII(activity, openShareResult);
    }

    public final void LJIIIZ(FragmentActivity fragmentActivity, C0LFF c0lff, Throwable th) {
        Throwable th2 = null;
        if (th instanceof CompositeException) {
            List<Throwable> exceptions = ((CompositeException) th).getExceptions();
            Intrinsics.checkNotNullExpressionValue(exceptions, "getExceptions(...)");
            boolean z = false;
            for (Throwable th3 : exceptions) {
                if (th3 instanceof ShareException) {
                    z = true;
                    th2 = th3;
                } else {
                    C535900KtF.LIZJ("SharePipeline", "分享过程发生非开平异常", th3);
                    String qualifiedName = Reflection.getOrCreateKotlinClass(th3.getClass()).getQualifiedName();
                    if (qualifiedName != null) {
                        List<String> listLIZ = c0lff.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("异常");
                        sb.append(qualifiedName);
                        listLIZ.add(StringBuilderCache.release(sb));
                    }
                }
            }
            if (!z) {
                CrashlyticsWrapper.catchException((Exception) th);
            }
            th = th2;
        } else if (!(th instanceof ShareException)) {
            C535900KtF.LIZJ("SharePipeline", "分享过程中发生非开平异常", th);
            String qualifiedName2 = Reflection.getOrCreateKotlinClass(th.getClass()).getQualifiedName();
            if (qualifiedName2 != null) {
                List<String> listLIZ2 = c0lff.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("异常");
                sb2.append(qualifiedName2);
                listLIZ2.add(StringBuilderCache.release(sb2));
            }
            if (th instanceof Exception) {
                CrashlyticsWrapper.catchException((Exception) th);
            }
            th = null;
        }
        ShareException shareException = (ShareException) th;
        if (shareException != null) {
            List<String> listLIZ3 = c0lff.LIZ();
            int i = c0lff.LJFF;
            CharsKt.checkRadix(16);
            String string = Integer.toString(i, 16);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            listLIZ3.add(string);
            c0lff.LIZ().add(String.valueOf(shareException.getCode()));
        }
        if (c0lff.LJIIIIZZ().LJFF()) {
            final String str = c0lff.LJJIZ;
            if (StringUtilsKt.isNonNullOrEmpty(str) && str != null && str.length() != 0) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0HhL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (DeviceUtils.isOppo()) {
                            AppContextManager appContextManager = AppContextManager.INSTANCE;
                            View viewInflate = LayoutInflater.from(appContextManager.getApplicationContext()).inflate(R.layout.__res_0x7f0d0c25, (ViewGroup) null);
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text)).setText(str);
                            Toast toast = new Toast(appContextManager.getApplicationContext());
                            toast.setView(viewInflate);
                            toast.setDuration(0);
                            toast.setGravity(17, 0, 0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
                            return;
                        }
                        Toast toastMakeText = Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), str, 1);
                        toastMakeText.setGravity(17, 0, 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
                    }
                });
            }
        }
        int i2 = c0lff.LJJIL;
        String str2 = c0lff.LJJIZ;
        if (str2 == null) {
            str2 = "";
        }
        ShareContext shareContext = this.LIZIZ;
        if (shareContext == null) {
            shareContext = new ShareContext(new Bundle());
        }
        LJIIIIZZ(fragmentActivity, c0lff, new OpenShareResult(i2, str2, 0, shareContext, c0lff.LJIL));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0LGx, io.reactivex.SingleObserver] */
    public final C544480LGx LJIIJJI(final FragmentActivity activity, final C0LFF shareData, final boolean z, Function1 function1) throws Throwable {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        this.LIZIZ = shareData.LJII();
        ?? r3 = new AbstractC1628680sNL<C0LFF>() { // from class: X.0LGx
            @Override // X.AbstractC1628680sNL
            public final void LIZ() {
                C535900KtF.LJ("SharePipeline", " onStart");
                this.b.LJ.LJIIIIZZ(shareData);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C535900KtF.LIZJ("SharePipeline", "share Fail in open stage", e);
                this.b.LJIIIZ(activity, shareData, e);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(Object t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                C535900KtF.LJ("SharePipeline", " dispose onSuccess");
                if (z) {
                    SharePipeline sharePipeline = this.b;
                    C0LFF c0lff = shareData;
                    sharePipeline.getClass();
                    C535900KtF.LJ("SharePipeline", "onOpenStageSuccess");
                    sharePipeline.LJ.LJII(c0lff);
                    sharePipeline.LJIIJ(c0lff, true, "success");
                }
            }
        };
        List<String> list = ShareCheck.LIZ;
        Flowable flowableLJIILL = ShareCheck.LIZIZ(shareData, r3, this.LJFF).LJIILL(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(function1, (Function1<? super Long, Unit>) 666), 28)).observeOn(AndroidSchedulers.mainThread()).LJIILL(new AFunctionS445S0100000_12((Function1) new ALambdaS82S0110000_12(this, z, 18), 28));
        flowableLJIILL.getClass();
        new C1630850sQq(flowableLJIILL).doFinally(new Action() { // from class: X.0LEn
            @Override // io.reactivex.functions.Action
            public final void run() {
                if (z) {
                    shareData.LJIILLIIL(ShareStage.SHARE_FINISH, 100);
                    InterfaceC543840LEl interfaceC543840LEl = shareData.LJJLIIIIJ;
                    if (interfaceC543840LEl != null) {
                        interfaceC543840LEl.onFinish();
                    }
                }
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeWith(r3);
        return r3;
    }

    public static final class Companion {
        public static void LIZIZ(Activity activity, final OpenShareResult shareResult, final Function0 onBackThird, Function0 onStayInApp) {
            String string;
            String str;
            String str2;
            Bundle bundle;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(shareResult, "shareResult");
            Intrinsics.checkNotNullParameter(onBackThird, "onBackThird");
            Intrinsics.checkNotNullParameter(onStayInApp, "onStayInApp");
            final ShareContext shareContext = shareResult.LIZLLL;
            Bundle shareRequestBundle = shareContext.getShareRequestBundle();
            String str3 = "";
            if (shareRequestBundle == null || (bundle = shareRequestBundle.getBundle("_bytedance_params_extra")) == null || (string = bundle.getString("style_id")) == null) {
                string = "";
            }
            int shareMobType = shareResult.LIZLLL.getShareMobType() & 61440;
            String str4 = ProfileManager.VERSION;
            if (shareMobType == 4096) {
                str = "0";
            } else if (shareMobType != 12288) {
                str = ProfileManager.VERSION;
            } else {
                str = "2";
            }
            String string2 = shareContext.mAppName;
            if (string2 == null) {
                string2 = activity.getString(R.string.__res_0x7f116570);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final ALambdaS13S2400000_12 aLambdaS13S2400000_12 = new ALambdaS13S2400000_12(shareContext, (ShareContext) str, string, (String) activity, (Activity) shareResult, (OpenShareResult) onStayInApp, (Function0<Unit>) 2);
            final String str5 = string;
            final String str6 = str;
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline$Companion$showSaveDraftDialog$onBackToThirdPlatform$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    String str7;
                    String str8;
                    C0LHO.LJIIIIZZ(shareContext.mClientKey, str5);
                    ShareContext shareContext2 = shareContext;
                    String str9 = shareContext2.mClientKey;
                    String str10 = "";
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (shareContext2.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
                        str7 = "open_record";
                    } else {
                        str7 = "share_to_tools";
                    }
                    String str11 = str6;
                    ShareContext shareContext3 = shareContext;
                    String str12 = shareContext3.mCallerSDKVersion;
                    if (str12 != null) {
                        str10 = str12;
                    }
                    if (shareContext3.coldBoot) {
                        str8 = ProfileManager.VERSION;
                    } else {
                        str8 = "0";
                    }
                    C0LHO.LJ(str9, str7, str11, str10, str8, null, "return", String.valueOf(ShareCallbackMob.TerminalPage.VIDEO_EDIT.ordinal()), "local_item", null);
                    C0LI7 c0li7LJ = shareResult.LJ.LJ();
                    if (c0li7LJ != null) {
                        c0li7LJ.LIZ("draft_dialog_back_third");
                    }
                    onBackThird.invoke();
                    return Unit.INSTANCE;
                }
            };
            DYShareResultPopDialog dYShareResultPopDialog = new DYShareResultPopDialog(activity, string2, "share saved", new C05YP() { // from class: X.0LHC
                @Override // X.C05YP
                public final void LIZ() {
                    booleanRef.element = true;
                    aLambdaS13S2400000_12.invoke();
                }

                @Override // X.C05YP
                public final void LIZIZ() {
                    booleanRef.element = true;
                    function0.invoke();
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dYShareResultPopDialog, new ADListenerS426S0200000_12(booleanRef, aLambdaS13S2400000_12, 6));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dYShareResultPopDialog);
            String str7 = shareContext.mClientKey;
            if (str7 == null) {
                str7 = "";
            }
            if (shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
                str2 = "open_record";
            } else {
                str2 = "share_to_tools";
            }
            String str8 = shareContext.mCallerSDKVersion;
            if (str8 != null) {
                str3 = str8;
            }
            if (!shareContext.coldBoot) {
                str4 = "0";
            }
            C0LHO.LJI(str7, str2, str, str3, str4, null, String.valueOf(ShareCallbackMob.TerminalPage.VIDEO_EDIT.ordinal()), "local_item", null);
        }

        public static void LIZ(Activity activity, OpenShareResult shareResult, final Function0 onBackThird, Function0 onStayInApp, String str) throws JSONException {
            final String str2;
            final String str3;
            String str4;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(shareResult, "shareResult");
            Intrinsics.checkNotNullParameter(onBackThird, "onBackThird");
            Intrinsics.checkNotNullParameter(onStayInApp, "onStayInApp");
            final ShareContext shareContext = shareResult.LIZLLL;
            final C0LGG c0lgg = shareResult.LJ;
            C0LI7 c0li7LJ = c0lgg.LJ();
            if (c0li7LJ != null) {
                c0li7LJ.LIZ("show_publish_dialog");
            }
            int shareMobType = shareContext.getShareMobType() & 61440;
            String str5 = ProfileManager.VERSION;
            if (shareMobType == 4096) {
                str2 = "0";
            } else if (shareMobType != 12288) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "2";
            }
            if ((shareContext.getShareMobType() & 255) == 5) {
                str3 = "dy_item";
            } else {
                str3 = "local_item";
            }
            String string = shareContext.mAppName;
            if (string == null) {
                string = activity.getString(R.string.__res_0x7f116570);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            final ShareCallbackMob.TerminalPage terminalPageLIZ = C544470LGw.LIZ(shareContext);
            final ALambdaS13S2400000_12 aLambdaS13S2400000_12 = new ALambdaS13S2400000_12(shareContext, (ShareContext) str2, (String) terminalPageLIZ, (ShareCallbackMob.TerminalPage) str3, (String) c0lgg, (C0LGG) onStayInApp, (Function0<Unit>) 1);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            DYShareResultPopDialog dYShareResultPopDialog = new DYShareResultPopDialog(activity, string, "share success", new C05YP() { // from class: X.0LHB
                @Override // X.C05YP
                public final void LIZ() {
                    booleanRef.element = true;
                    aLambdaS13S2400000_12.invoke();
                }

                @Override // X.C05YP
                public final void LIZIZ() throws JSONException {
                    String str6;
                    String str7;
                    Bundle bundle;
                    String string2;
                    booleanRef.element = true;
                    ShareContext shareContext2 = shareContext;
                    String str8 = shareContext2.mClientKey;
                    String str9 = "";
                    if (str8 == null) {
                        str8 = "";
                    }
                    if (shareContext2.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
                        str6 = "open_record";
                    } else {
                        str6 = "share_to_tools";
                    }
                    String str10 = str2;
                    ShareContext shareContext3 = shareContext;
                    String str11 = shareContext3.mCallerSDKVersion;
                    if (str11 == null) {
                        str11 = "";
                    }
                    if (shareContext3.coldBoot) {
                        str7 = ProfileManager.VERSION;
                    } else {
                        str7 = "0";
                    }
                    C0LHO.LJ(str8, str6, str10, str11, str7, null, "return", String.valueOf(terminalPageLIZ.ordinal()), str3, c0lgg.LJIIIIZZ());
                    ShareContext shareContext4 = shareContext;
                    String str12 = shareContext4.mClientKey;
                    Bundle shareRequestBundle = shareContext4.getShareRequestBundle();
                    if (shareRequestBundle != null && (bundle = shareRequestBundle.getBundle("_bytedance_params_extra")) != null && (string2 = bundle.getString("style_id")) != null) {
                        str9 = string2;
                    }
                    C0LHO.LJIIIIZZ(str12, str9);
                    C0LI7 c0li7LJ2 = c0lgg.LJ();
                    if (c0li7LJ2 != null) {
                        c0li7LJ2.LIZ("publish_dialog_back_third");
                    }
                    onBackThird.invoke();
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dYShareResultPopDialog, new ADListenerS426S0200000_12(booleanRef, aLambdaS13S2400000_12, 5));
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                dYShareResultPopDialog.setBackText(str);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dYShareResultPopDialog);
            String str6 = shareContext.mClientKey;
            if (str6 == null) {
                str6 = "";
            }
            if (shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
                str4 = "open_record";
            } else {
                str4 = "share_to_tools";
            }
            String str7 = shareContext.mCallerSDKVersion;
            if (str7 == null) {
                str7 = "";
            }
            if (!shareContext.coldBoot) {
                str5 = "0";
            }
            String str8 = str7;
            C0LHO.LJI(str6, str4, str2, str8, str5, null, String.valueOf(terminalPageLIZ.ordinal()), str3, c0lgg.LJIIIIZZ());
        }
    }

    @Override // X.C0LHD
    public final void LIZIZ(final Activity activity, EndResult result, ShareContext shareContext, PublishModel model) {
        int iIntValue;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Intrinsics.checkNotNullParameter(model, "model");
        C535900KtF.LIZ("SharePipeline", "onToolPublishFinish");
        final C0LGG c0lggLIZ = C0LGH.LIZ(shareContext.openShareExtra);
        if (!(result instanceof C519560KJb)) {
            if (result instanceof C502410JgK) {
                c0lggLIZ.LJIILL(((C502410JgK) result).LIZ.itemAwemeId);
                final OpenShareResult openShareResult = new OpenShareResult(20000, "Success", 1, shareContext, c0lggLIZ);
                this.LJ.LIZIZ(openShareResult);
                boolean zFromDraft = model.getEditModel().fromDraft();
                int shareMobType = shareContext.getShareMobType() & 61440;
                if (!zFromDraft && (strLIZLLL = c0lggLIZ.LIZLLL()) != null && strLIZLLL.length() > 0 && shareMobType == 12288 && C0LEE.LIZLLL().getH5DialogShow() == 1 && activity != null) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline$onToolPublishFinish$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            Activity activity2 = activity;
                            OpenShareResult openShareResult2 = openShareResult;
                            SharePipeline.Companion.LIZ(activity2, openShareResult2, new ALambdaS132S0400000_12(openShareResult2, this, activity2, c0lggLIZ, 14), new ALambdaS286S0300000_12(openShareResult, this, activity, 26), C0LEE.LIZLLL().getDialogCustomBackText());
                        }
                    });
                    return;
                }
                String str = shareContext.mClientKey;
                if (str != null && str.length() > 0 && shareContext.mNeedShowDialog && shareMobType == 8192 && activity != null) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline$onToolPublishFinish$2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            Activity activity2 = activity;
                            OpenShareResult openShareResult2 = openShareResult;
                            SharePipeline.Companion.LIZ(activity2, openShareResult2, new ALambdaS286S0300000_12(openShareResult2, this, activity2, 27), new ALambdaS286S0300000_12(openShareResult, this, activity, 28), null);
                        }
                    });
                    return;
                } else {
                    LJII(activity, openShareResult);
                    return;
                }
            }
            if (result instanceof C520050KKy) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("开平分享发布失败，err = ");
                C520050KKy c520050KKy = (C520050KKy) result;
                sb.append(c520050KKy.LIZ);
                String strRelease = StringBuilderCache.release(sb);
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(c520050KKy.LIZ.LIZ);
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 20001;
                }
                OpenShareResult openShareResult2 = new OpenShareResult(iIntValue, strRelease, 1, shareContext, c0lggLIZ);
                this.LJ.LIZIZ(openShareResult2);
                LJII(activity, openShareResult2);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
