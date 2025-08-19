package kotlin.jvm.internal;

import X.C147P;
import X.C148D;
import X.C19273010Ll;
import X.C202550147d;
import X.InterfaceC410620Fwf;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.data.FeedDataOperation;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareAwemeDetailsResp;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareGuestModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS25S1201000_40 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS25S1201000_40 aLambdaS25S1201000_40, Object obj) {
        String str;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        BaseResponse baseResponse = (BaseResponse) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (baseResponse == null || (serverTimeExtra = baseResponse.extra) == null || (str = serverTimeExtra.logid) == null) {
            str = "";
        }
        linkedHashMap.put("log_id", str);
        if (baseResponse.error_code == 0) {
            ((DuetAndDownloadPermissionDialog) aLambdaS25S1201000_40.l2).changeDownloadRequestSuccess((Aweme) aLambdaS25S1201000_40.l1, aLambdaS25S1201000_40.i3, aLambdaS25S1201000_40.s0, linkedHashMap);
        } else {
            DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog = (DuetAndDownloadPermissionDialog) aLambdaS25S1201000_40.l2;
            Intrinsics.checkNotNull(baseResponse);
            duetAndDownloadPermissionDialog.changeDownloadRequestFail(baseResponse, aLambdaS25S1201000_40.i3, linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S1201000_40 aLambdaS25S1201000_40, Object obj) {
        String string;
        FeedDataOperation feedDataOperation = (FeedDataOperation) obj;
        InsertResult insertResultLJIILL = ((FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS25S1201000_40.l2).LIZIZ.LJIILL(aLambdaS25S1201000_40.s0, (Aweme) aLambdaS25S1201000_40.l1, aLambdaS25S1201000_40.i3);
        Aweme aweme = (Aweme) aLambdaS25S1201000_40.l1;
        int i = aLambdaS25S1201000_40.i3;
        if (feedDataOperation != null) {
            if (insertResultLJIILL == null || (string = Integer.valueOf(insertResultLJIILL.getStatusCode()).toString()) == null) {
                string = "-999";
            }
            feedDataOperation.appendParam("status_code", string);
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            feedDataOperation.appendParam("aid", aid);
            feedDataOperation.appendParam("position", String.valueOf(i));
        }
        return insertResultLJIILL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S1201000_40 aLambdaS25S1201000_40, Object obj) {
        String string;
        FeedDataOperation feedDataOperation = (FeedDataOperation) obj;
        InsertResult insertResultLJIIJJI = ((FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS25S1201000_40.l2).LIZIZ.LJIIJJI(aLambdaS25S1201000_40.s0, (Aweme) aLambdaS25S1201000_40.l1, aLambdaS25S1201000_40.i3);
        Aweme aweme = (Aweme) aLambdaS25S1201000_40.l1;
        int i = aLambdaS25S1201000_40.i3;
        if (feedDataOperation != null) {
            if (insertResultLJIIJJI == null || (string = Integer.valueOf(insertResultLJIIJJI.getStatusCode()).toString()) == null) {
                string = "-999";
            }
            feedDataOperation.appendParam("status_code", string);
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            feedDataOperation.appendParam("aid", aid);
            feedDataOperation.appendParam("position", String.valueOf(i));
        }
        return insertResultLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS25S1201000_40 aLambdaS25S1201000_40, Object obj) {
        String str;
        FeedShareAwemeDetailsResp feedShareAwemeDetailsResp = (FeedShareAwemeDetailsResp) obj;
        ((FeedShareGuestModel) aLambdaS25S1201000_40.l2).e.remove(Integer.valueOf(aLambdaS25S1201000_40.i3));
        C147P.LIZJ((FeedShareGuestModel) aLambdaS25S1201000_40.l2, "fetchFeedShareBatchAweme success");
        String str2 = ((C202550147d) aLambdaS25S1201000_40.l1).LIZJ;
        String str3 = aLambdaS25S1201000_40.s0;
        List<String> listLJJLIIIJLJLI = feedShareAwemeDetailsResp.LJJLIIIJLJLI();
        BaseResponse.ServerTimeExtra serverTimeExtra = feedShareAwemeDetailsResp.extra;
        if (serverTimeExtra != null) {
            str = serverTimeExtra.logid;
        } else {
            str = null;
        }
        C19273010Ll.LJ("fetch_aweme", str2, "guest", str3, str, listLJJLIIIJLJLI);
        ((FeedShareGuestModel) aLambdaS25S1201000_40.l2).handleData(feedShareAwemeDetailsResp);
        List<InterfaceC410620Fwf> list = ((FeedShareGuestModel) aLambdaS25S1201000_40.l2).mNotifyListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S1201000_40 aLambdaS25S1201000_40, Object obj) {
        String string;
        FeedDataOperation feedDataOperation = (FeedDataOperation) obj;
        InsertResult insertResultLJ = ((FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS25S1201000_40.l2).LIZIZ.LJ(aLambdaS25S1201000_40.i3, aLambdaS25S1201000_40.s0, (List) aLambdaS25S1201000_40.l1);
        List list = (List) aLambdaS25S1201000_40.l1;
        int i = aLambdaS25S1201000_40.i3;
        if (feedDataOperation != null) {
            if (insertResultLJ == null || (string = Integer.valueOf(insertResultLJ.getStatusCode()).toString()) == null) {
                string = "-999";
            }
            feedDataOperation.appendParam("status_code", string);
            ArrayList arrayList = new ArrayList(list);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Aweme) it.next()).getAid());
            }
            feedDataOperation.appendParam("aid", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            feedDataOperation.appendParam("position", String.valueOf(i));
            feedDataOperation.appendParam("size", String.valueOf(list.size()));
        }
        return insertResultLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS25S1201000_40 aLambdaS25S1201000_40, Object obj) {
        String str;
        FeedDataOperation feedDataOperation = (FeedDataOperation) obj;
        Boolean boolValueOf = Boolean.valueOf(((FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS25S1201000_40.l2).LIZIZ.LJIIIIZZ(aLambdaS25S1201000_40.i3, aLambdaS25S1201000_40.s0, (List) aLambdaS25S1201000_40.l1));
        int i = aLambdaS25S1201000_40.i3;
        List list = (List) aLambdaS25S1201000_40.l1;
        boolean zBooleanValue = boolValueOf.booleanValue();
        if (feedDataOperation != null) {
            if (zBooleanValue) {
                str = "0";
            } else {
                str = "-999";
            }
            feedDataOperation.appendParam("status_code", str);
            feedDataOperation.appendParam("position", String.valueOf(i));
            ArrayList arrayList = new ArrayList(list);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Aweme) it.next()).getAid());
            }
            feedDataOperation.appendParam("aid", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            feedDataOperation.appendParam("size", String.valueOf(list.size()));
        }
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS25S1201000_40 aLambdaS25S1201000_40, Object obj) {
        String errorMsg;
        String str;
        Throwable th = (Throwable) obj;
        FeedShareGuestModel feedShareGuestModel = (FeedShareGuestModel) aLambdaS25S1201000_40.l2;
        int errorCode = 0;
        feedShareGuestModel.mIsLoading = false;
        feedShareGuestModel.e.remove(Integer.valueOf(aLambdaS25S1201000_40.i3));
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            errorCode = apiServerException.getErrorCode();
            errorMsg = apiServerException.getErrorMsg();
            Intrinsics.checkNotNullExpressionValue(errorMsg, "getErrorMsg(...)");
        } else {
            errorMsg = "";
        }
        if (C148D.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request Fail:");
            sb.append(th);
            IMLog.e("MsgLogger", StringBuilderCache.release(sb));
        }
        C147P.LIZJ((FeedShareGuestModel) aLambdaS25S1201000_40.l2, "fetchFeedShareBatchAweme failed");
        if (th instanceof Exception) {
            C202550147d c202550147d = (C202550147d) aLambdaS25S1201000_40.l1;
            if (c202550147d != null) {
                str = c202550147d.LIZJ;
            } else {
                str = null;
            }
            C19273010Ll.LIZLLL("fetch_aweme", str, "guest", aLambdaS25S1201000_40.s0, String.valueOf(errorCode), errorMsg);
            List<InterfaceC410620Fwf> list = ((FeedShareGuestModel) aLambdaS25S1201000_40.l2).mNotifyListeners;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC410620Fwf) it.next()).onFailed((Exception) th);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S1201000_40(FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate, FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate2, List<Aweme> list, int i, String str) {
        super(1);
        this.$t = str;
        this.l2 = iFeedDataContextDelegate;
        this.l1 = iFeedDataContextDelegate2;
        this.i3 = list;
        this.s0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1201000_40(FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate, Aweme aweme, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = iFeedDataContextDelegate;
        this.l1 = aweme;
        this.i3 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1201000_40(FeedShareGuestModel feedShareGuestModel, int i, C202550147d c202550147d, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = feedShareGuestModel;
        this.i3 = i;
        this.l1 = c202550147d;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1201000_40(DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog, Aweme aweme, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = duetAndDownloadPermissionDialog;
        this.l1 = aweme;
        this.i3 = i;
        this.s0 = str;
    }
}
