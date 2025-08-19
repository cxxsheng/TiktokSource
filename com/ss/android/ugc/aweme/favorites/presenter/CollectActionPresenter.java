package com.ss.android.ugc.aweme.favorites.presenter;

import X.C0G80;
import X.C1341450ku4;
import X.C1341480ku7;
import X.C2244551CmQ;
import X.C999690c0q;
import X.InterfaceC1340780ksz;
import X.InterfaceC1341470ku6;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.CollectionSuccessSnackBarManager;
import com.ss.android.ugc.aweme.profile.ProfileOutServiceImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.ui.CollectionToastOpt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import kotlin.Lazy;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class CollectActionPresenter extends C2244551CmQ<C0G80<BaseResponse>, InterfaceC1341470ku6> {
    public Aweme aweme;
    public InterfaceC1340780ksz collectView;
    public boolean hasCollects;
    public String id;
    public int mAction;
    public boolean mBanNoticeStyleExperiment;
    public int type;
    public String enterFrom = "";
    public String callFrom = "";
    public boolean showUnCollectToast = true;
    public boolean showCollectToast = true;
    public String guideCollectName = "";
    public Bundle extra = new Bundle();

    public static /* synthetic */ Void lambda$sendIgnoreResultRequest$0(Task task) {
        return null;
    }

    public Boolean shouldShowNoticeNewStyle() {
        return Boolean.valueOf(!this.mBanNoticeStyleExperiment);
    }

    public CollectActionPresenter() {
        bindModel(new C1341450ku4(this));
    }

    private void storeFirstCollectData() {
        if (!Keva.getRepo("collect").getBoolean("first_favourite_success", false) && this.mAction == 1) {
            Keva.getRepo("collect").storeBoolean("first_favourite_success", true);
        }
    }

    private void handleCreatorAcademyCollect() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        if (this.mAction == 1) {
            if (!DetailFeedServiceImpl.LIZ().showCreatorAcademyCollectDialog()) {
                DmtToast.makePositiveToast(currentActivity, R.string.__res_0x7f1115c4).show();
                return;
            }
            return;
        }
        DmtToast.makePositiveToast(currentActivity, R.string.__res_0x7f110fa2).show();
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onSuccess() {
        boolean zLJJJ;
        int i;
        BaseResponse baseResponse;
        C1341480ku7 c1341480ku7 = new C1341480ku7();
        c1341480ku7.LIZ = Integer.valueOf(this.mAction);
        c1341480ku7.LIZIZ = this.aweme;
        EventBusWrapper.post(c1341480ku7);
        if (this.type == 2 && this.mAction == 1) {
            EventBusWrapper.post(new C999690c0q(this.id));
        }
        int i2 = this.type;
        if (i2 == 4) {
            if (this.mAction == 0) {
                DmtToast.makePositiveToast(AppMonitor.INSTANCE.getCurrentActivity(), R.string.__res_0x7f110fb1).show();
            }
        } else if (i2 == 6) {
            if (this.mAction == 2) {
                DmtToast.makePositiveToast(AppMonitor.INSTANCE.getCurrentActivity(), R.string.__res_0x7f110fa2).show();
            }
        } else if (i2 == 10) {
            handleCreatorAcademyCollect();
        } else {
            if (i2 != 3 && i2 != 5 && (i2 != 1 || !TextUtils.equals(this.enterFrom, "single_song"))) {
                if (this.mAction == 1) {
                    zLJJJ = ProfileOutServiceImpl.LIZ().LJJJ(this.mAction, this.type, this.aweme, this.id, this.enterFrom, this.hasCollects, this.guideCollectName, this.collectView, this.extra);
                } else {
                    zLJJJ = false;
                }
                if (this.showCollectToast && !shouldShowNoticeNewStyle().booleanValue() && this.type == 2 && !zLJJJ) {
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (this.mAction == 1) {
                        i = R.string.__res_0x7f1115c4;
                    } else {
                        i = R.string.__res_0x7f110fa2;
                    }
                    DmtToast.makePositiveToast(currentActivity, i).show();
                }
            }
            if (this.mAction == 0 && this.type == 2) {
                Lazy lazy = CollectionToastOpt.LIZ;
                if (((Number) lazy.getValue()).intValue() == 3) {
                    CollectionSuccessSnackBarManager collectionSuccessSnackBarManagerLJIIJ = CommonFeedServiceImpl.LJJJ().LJIIJ();
                    if (collectionSuccessSnackBarManagerLJIIJ != null) {
                        collectionSuccessSnackBarManagerLJIIJ.LIZIZ(this.enterFrom);
                    }
                } else if (((Number) lazy.getValue()).intValue() == 1) {
                    Context currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity2 == null) {
                        currentActivity2 = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    DmtToast.makePositiveToast(currentActivity2, R.string.__res_0x7f110fa2).show();
                }
            }
        }
        if (this.mView != 0) {
            T t2 = this.mModel;
            if (t2 == 0) {
                baseResponse = null;
            } else {
                baseResponse = (BaseResponse) t2.getData();
            }
            ((InterfaceC1341470ku6) this.mView).onCollectSuccess(baseResponse);
        }
        storeFirstCollectData();
        monitorActionStatus(true, null);
    }

    public void bindCollectView(InterfaceC1340780ksz interfaceC1340780ksz) {
        this.collectView = interfaceC1340780ksz;
    }

    public void setCallFrom(String str) {
        this.callFrom = str;
    }

    public void setShowCollectToast(boolean z) {
        this.showCollectToast = z;
    }

    public void setShowUnCollectToast(boolean z) {
        this.showUnCollectToast = z;
    }

    public void sendIgnoreResultRequest(Task<BaseResponse> task) {
        task.continueWith(new Continuation() { // from class: X.0ku5
            @Override // bolts.Continuation
            public final Object then(Task task2) {
                return CollectActionPresenter.lambda$sendIgnoreResultRequest$0(task2);
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public void setEnterFrom(String str) {
        this.enterFrom = str;
        if (str == null) {
            this.enterFrom = "";
        }
    }

    private void showFailedTips(Exception exc) {
        int i;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            switch (apiServerException.getErrorCode()) {
                case 3007005:
                case 3009007:
                case 3009008:
                    if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                        if (currentActivity == null) {
                            return;
                        }
                        DuxToast.showText(currentActivity, apiServerException.getErrorMsg());
                        return;
                    }
                    break;
            }
        }
        if (currentActivity != null) {
            if (this.mAction == 1) {
                i = R.string.__res_0x7f111588;
            } else {
                i = R.string.__res_0x7f110fa1;
            }
            DuxToast.showText(currentActivity, i);
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
        CollectionSuccessSnackBarManager collectionSuccessSnackBarManagerLJIIJ;
        int i;
        int i2 = this.type;
        if (i2 == 4) {
            int i3 = this.mAction;
            if (i3 == 1) {
                DmtToast.makeNegativeToast(AppMonitor.INSTANCE.getCurrentActivity(), R.string.__res_0x7f1168b3).show();
            } else if (i3 == 0) {
                DmtToast.makeNegativeToast(AppMonitor.INSTANCE.getCurrentActivity(), R.string.__res_0x7f110fb0).show();
            }
        } else if (i2 == 5) {
            ApiServerException apiServerException = (ApiServerException) exc;
            if (apiServerException.getErrorCode() == 4) {
                DmtToast.makeNegativeToast(AppMonitor.INSTANCE.getCurrentActivity(), apiServerException.getErrorMsg()).show();
            } else {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (this.mAction == 1) {
                    i = R.string.__res_0x7f111588;
                } else {
                    i = R.string.__res_0x7f110fa1;
                }
                DmtToast.makeNegativeToast(currentActivity, i).show();
            }
        } else {
            showFailedTips(exc);
            if (shouldShowNoticeNewStyle().booleanValue() && this.type == 2 && (collectionSuccessSnackBarManagerLJIIJ = CommonFeedServiceImpl.LJJJ().LJIIJ()) != null) {
                collectionSuccessSnackBarManagerLJIIJ.LIZJ();
            }
        }
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC1341470ku6) k).onCollectFailed(exc);
        }
        monitorActionStatus(false, exc);
    }

    public void appendExtraParam(String str, Boolean bool) {
        if (!TextUtils.isEmpty(str)) {
            this.extra.putBoolean(str, bool.booleanValue());
        }
    }

    private void monitorActionStatus(boolean z, Exception exc) {
        int errorCode;
        int i = 2;
        if (this.type != 2) {
            return;
        }
        int i2 = !z ? 1 : 0;
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        String str = "";
        sb.append("");
        sb.append(i2);
        map.put("status", StringBuilderCache.release(sb));
        map.put("enter_from", this.enterFrom);
        map.put("call_from", this.callFrom);
        if (!z) {
            int i3 = 0;
            if (exc instanceof NetworkNotAvailabeException) {
                errorCode = -1;
            } else {
                errorCode = 0;
            }
            if (exc instanceof CronetIOException) {
                CronetIOException cronetIOException = (CronetIOException) exc;
                if (400 <= cronetIOException.getStatusCode() && 600 > cronetIOException.getStatusCode()) {
                    errorCode = cronetIOException.getStatusCode();
                    i3 = 1;
                } else {
                    errorCode = -2;
                    i3 = 2;
                }
            }
            if (exc instanceof ApiServerException) {
                errorCode = ((ApiException) exc).getErrorCode();
                if (400 <= errorCode && 600 > errorCode) {
                    i = 1;
                }
            } else {
                i = i3;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(errorCode);
            map.put("error_code", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(i);
            map.put(PushMessageHelper.ERROR_TYPE, StringBuilderCache.release(sb3));
        }
        JSONObject jSONObject = new JSONObject(map);
        int i4 = this.mAction;
        if (i4 == 1) {
            str = "collect_video";
        } else if (i4 == 0) {
            str = "uncollect_video";
        }
        MonitorUtils.monitorEvent(str, jSONObject, null, null);
    }
}
