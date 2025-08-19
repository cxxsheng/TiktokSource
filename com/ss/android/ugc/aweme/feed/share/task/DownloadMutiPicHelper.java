package com.ss.android.ugc.aweme.feed.share.task;

import X.C05CI;
import X.C0G0D;
import X.C1072300dtx;
import X.C16EO;
import X.C1994307ko;
import X.C20726115wm;
import X.C20726215wn;
import X.C20726415wp;
import X.C20727215wx;
import X.C20727315wy;
import X.C20728115x6;
import X.C21629519e6;
import X.C562730LvQ;
import X.InterfaceC20725015wb;
import X.InterfaceC20725615wh;
import Y.AActionS601S0100000_42;
import Y.AConsumerS129S0100000_42;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.share.DownloadImageAndMusicHelper;
import com.ss.android.ugc.aweme.feed.share.multiimage.MultiImageSelectionDialog;
import com.ss.android.ugc.aweme.feed.share.multiimage.MultiImageSelectionDialogType;
import com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS31S1400000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public final class DownloadMutiPicHelper {
    public final PthreadHandlerThreadV2 LIZ;
    public final TransmitHandler LIZIZ;
    public final C20726115wm LIZJ = new C20726115wm();
    public String LIZLLL = "share_event";
    public final Map<String, String> LJ = new LinkedHashMap();
    public final C20727215wx LJFF = new C20727215wx(this);
    public final C20727315wy LJI = new C20727315wy(this);

    public DownloadMutiPicHelper() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("DownLoadTaskCallBackThread");
        this.LIZ = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        Looper looper = pthreadHandlerThreadV2.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "DownloadMutiPicHelper_getCallBackHandler");
        this.LIZIZ = transmitHandler;
    }

    public static void LJIIJ(final Context mContext, final boolean z) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0joZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    DmtToast.makePositiveToast(mContext, R.string.__res_0x7f11813d).show();
                } else {
                    DmtToast.makeNegativeToast(mContext, R.string.__res_0x7f11813c).show();
                }
            }
        });
    }

    public final void LJIIJJI(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJ.put(key, value);
    }

    public static void LJIIIZ(final Dialog dialog, final Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (dialog == null) {
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.04RL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Dialog dialog2;
                Context context = mContext;
                if ((context instanceof Activity) && !((Activity) context).isFinishing() && dialog.isShowing() && (dialog2 = dialog) != null) {
                    dialog2.dismiss();
                }
            }
        });
    }

    public static boolean LIZ(DownloadMutiPicHelper downloadMutiPicHelper, Activity activity, Aweme aweme) {
        downloadMutiPicHelper.getClass();
        VideoControl videoControl = aweme.getVideoControl();
        if (videoControl != null && videoControl.preventDownloadType == 0) {
            return true;
        }
        DmtToast.makeNeutralToast(activity, R.string.__res_0x7f1119e9, 0).show();
        return false;
    }

    public final void LJ(final Activity activity, final Aweme aweme, final String enterFrom, String downloadMethod) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(downloadMethod, "downloadMethod");
        ToolsLogUtil.i(C20726415wp.LIZIZ, "downloadImageAndConvertToMp4");
        if (!LIZ(this, activity, aweme)) {
            return;
        }
        this.LIZLLL = downloadMethod;
        if (aweme.getAwemeType() == 68) {
            LJIIJJI("content_type", "multi_photo");
        } else {
            LJIIJJI("content_type", "slideshow");
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = this.LIZLLL;
        C1994307ko.b.getClass();
        C1072300dtx.LIZIZ(0, aweme, enterFrom, str, C562730LvQ.LIZ(activity).getFromGroupId(), this.LJ);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("pic_cnt", C0G0D.LIZ(aweme.images).size());
        eventMapBuilder.appendParam("start_download", jCurrentTimeMillis);
        eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilder.appendParam("is_server_watermark", 1);
        eventMapBuilder.appendParam("is_self_video", Boolean.valueOf(C21629519e6.LJJJJLL(aweme)));
        eventMapBuilder.appendParam("download_method", this.LIZLLL);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("download_id", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_start", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "mobDownloadStart", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;JLjava/lang/String;)V", "0");
        UGPermissionsCert.LIZ.getClass();
        UGFileUtilsKt.doWithStoragePermission(activity, UGPermissionsCert.LJIIJJI, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper$downloadImageAndConvertToMp4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                MainThreadExecutor mainThreadExecutor = MainThreadExecutor.INSTANCE;
                final Activity activity2 = activity;
                final Aweme aweme2 = aweme;
                final DownloadMutiPicHelper downloadMutiPicHelper = this;
                final String str2 = enterFrom;
                final long j = jCurrentTimeMillis;
                final String str3 = string;
                mainThreadExecutor.LIZ(500L, new Runnable() { // from class: com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper$downloadImageAndConvertToMp4$1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final DownloadImageAndMusicHelper downloadImageAndMusicHelper = new DownloadImageAndMusicHelper(activity2, aweme2);
                        Activity activity3 = activity2;
                        final AwemeCancelableProgressDialog awemeCancelableProgressDialogShow = AwemeCancelableProgressDialog.show(activity3, activity3.getResources().getString(R.string.__res_0x7f11816d));
                        awemeCancelableProgressDialogShow.setCancelViewVisible(true, 1.0f, activity2);
                        awemeCancelableProgressDialogShow.setOnCancelViewListener(new C05CI() { // from class: X.15x5
                            @Override // X.C05CI
                            public final void LIZ() {
                                downloadImageAndMusicHelper.LIZ();
                                awemeCancelableProgressDialogShow.dismiss();
                            }
                        });
                        ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(awemeCancelableProgressDialogShow, 230);
                        final DownloadMutiPicHelper downloadMutiPicHelper2 = downloadMutiPicHelper;
                        final Aweme aweme3 = aweme2;
                        final String str4 = str2;
                        final long j2 = j;
                        final String str5 = str3;
                        final Activity activity4 = activity2;
                        downloadImageAndMusicHelper.LIZJ(aLambdaS926S0100000_42, new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper.downloadImageAndConvertToMp4.1.1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str6) {
                                boolean zBooleanValue = bool.booleanValue();
                                String errorMsg = str6;
                                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                if (zBooleanValue) {
                                    DownloadMutiPicHelper downloadMutiPicHelper3 = downloadMutiPicHelper2;
                                    List<ImageUrlStruct> listLIZ = C0G0D.LIZ(aweme3.images);
                                    Aweme aweme4 = aweme3;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str4);
                                    sb.append(":ConvertToMp4");
                                    downloadMutiPicHelper3.LJII(listLIZ, aweme4, StringBuilderCache.release(sb), j2, str5, 1, null);
                                    DmtToast.makePositiveToast(activity4, R.string.__res_0x7f11813d).show();
                                } else {
                                    DownloadMutiPicHelper downloadMutiPicHelper4 = downloadMutiPicHelper2;
                                    List<ImageUrlStruct> listLIZ2 = C0G0D.LIZ(aweme3.images);
                                    Aweme aweme5 = aweme3;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(str4);
                                    sb2.append(":ConvertToMp4");
                                    downloadMutiPicHelper4.LJII(listLIZ2, aweme5, StringBuilderCache.release(sb2), j2, str5, 0, errorMsg);
                                    DmtToast.makeNegativeToast(activity4, R.string.__res_0x7f11813c).show();
                                }
                                awemeCancelableProgressDialogShow.dismiss();
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJI(Aweme aweme, Activity activity, String enterFrom, String downloadMethod, List<Integer> list) {
        ImageUrlStruct imageUrlStruct;
        String curUserId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(downloadMethod, "downloadMethod");
        ToolsLogUtil.i(C20726415wp.LIZIZ, "downloadWithProgress");
        if (!LIZ(this, activity, aweme)) {
            return;
        }
        this.LIZLLL = downloadMethod;
        LJIIJJI("content_type", "multi_photo");
        List<ImageUrlStruct> list2 = aweme.images;
        if (list2 != null && list2.size() == 1) {
            C20726215wn c20726215wn = new C20726215wn();
            List<ImageUrlStruct> list3 = aweme.images;
            if (list3 != null && (imageUrlStruct = list3.get(0)) != null) {
                String string = JsonDslUtilKt.jsonArray(1).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                LJIIJJI("download_rank", string);
                this.LJ.put("pic_ratio", AwemeUtilKt.LJII(CollectionsKt__CollectionsJVMKt.listOf(imageUrlStruct)));
                String str = this.LIZLLL;
                C1994307ko.b.getClass();
                C1072300dtx.LIZIZ(0, aweme, enterFrom, str, C562730LvQ.LIZ(activity).getFromGroupId(), this.LJ);
                String authorUid = aweme.getAuthorUid();
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                if (iAccountUserServiceUserService != null) {
                    curUserId = iAccountUserServiceUserService.getCurUserId();
                } else {
                    curUserId = null;
                }
                c20726215wn.LJFF = TextUtils.equals(authorUid, curUserId);
                LIZJ(2, activity, aweme, this.LJFF, null, c20726215wn, enterFrom, CollectionsKt__CollectionsJVMKt.listOf(imageUrlStruct), true, false);
                return;
            }
            return;
        }
        MultiImageSelectionDialog multiImageSelectionDialog = new MultiImageSelectionDialog(enterFrom, activity, MultiImageSelectionDialogType.SAVE);
        multiImageSelectionDialog.show(aweme, list, new ALambdaS31S1400000_42(this, multiImageSelectionDialog, activity, aweme, enterFrom, 2), new ALambdaS154S1100000_29(enterFrom, aweme, 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x01aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final android.app.Activity r29, final com.ss.android.ugc.aweme.feed.model.Aweme r30, final java.lang.String r31, java.lang.String r32, final X.InterfaceC20725015wb r33) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper.LJFF(android.app.Activity, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, X.15wb):void");
    }

    public final void LJII(List<ImageUrlStruct> list, Aweme aweme, String str, long j, String str2, int i, String str3) {
        String str4 = str3;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("pic_cnt", list.size());
        eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilder.appendParam("impr_type", C16EO.LJIIJ(aweme));
        eventMapBuilder.appendParam("end_download", System.currentTimeMillis());
        eventMapBuilder.appendParam("is_server_watermark", 1);
        eventMapBuilder.appendParam("group_id", aweme.getGroupIdForMob());
        eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("is_self_video", Boolean.valueOf(C21629519e6.LJJJJLL(aweme)));
        eventMapBuilder.appendParam("duration", System.currentTimeMillis() - j);
        eventMapBuilder.appendParam("download_id", str2);
        eventMapBuilder.appendParam("retry_failed", 1);
        eventMapBuilder.appendParam("content_type", (String) ((LinkedHashMap) this.LJ).get("content_type"));
        eventMapBuilder.appendParam("package_size", -1);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str4);
        eventMapBuilder.appendParam("download_success", i);
        eventMapBuilder.appendParam("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_end", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "mobDownloadEnd", "(Ljava/util/List;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;JLjava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LIZIZ(DownloadMutiPicHelper downloadMutiPicHelper, Activity activity, Aweme aweme, String enterFrom, List list, String downloadMethod, boolean z, C20728115x6 c20728115x6, int i) {
        String curUserId;
        InterfaceC20725015wb dialogListener = c20728115x6;
        boolean z2 = z;
        List list2 = list;
        if ((i & 16) != 0) {
            list2 = null;
        }
        if ((i & 64) != 0) {
            z2 = false;
        }
        if ((i & 256) != 0) {
            dialogListener = downloadMutiPicHelper.LJFF;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(downloadMethod, "downloadMethod");
        Intrinsics.checkNotNullParameter(dialogListener, "dialogListener");
        ToolsLogUtil.i(C20726415wp.LIZIZ, "downPicCollection");
        if (LIZ(downloadMutiPicHelper, activity, aweme)) {
            List listLIZ = C0G0D.LIZ(aweme.images);
            LinkedList linkedList = new LinkedList();
            C20726215wn c20726215wn = new C20726215wn();
            downloadMutiPicHelper.LIZLLL = downloadMethod;
            downloadMutiPicHelper.LJIIJJI("content_type", "multi_photo");
            if (list2 != null) {
                int size = listLIZ.size() - 1;
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (iIntValue <= size && iIntValue >= 0) {
                        linkedList.add(listLIZ.get(iIntValue));
                    }
                }
                listLIZ = linkedList;
            }
            String authorUid = aweme.getAuthorUid();
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            c20726215wn.LJFF = TextUtils.equals(authorUid, curUserId);
            downloadMutiPicHelper.LJ.put("pic_ratio", AwemeUtilKt.LJII(listLIZ));
            if (list2 != null && !list2.isEmpty()) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((Number) it2.next()).intValue() + 1));
                }
                Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
                String string = JsonDslUtilKt.jsonArray(Arrays.copyOf(numArr, numArr.length)).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                downloadMutiPicHelper.LJIIJJI("download_rank", string);
            }
            String str = downloadMutiPicHelper.LIZLLL;
            C1994307ko.b.getClass();
            C1072300dtx.LIZIZ(0, aweme, enterFrom, str, C562730LvQ.LIZ(activity).getFromGroupId(), downloadMutiPicHelper.LJ);
            downloadMutiPicHelper.LIZJ(2, activity, aweme, dialogListener, null, c20726215wn, enterFrom, listLIZ, z2, false);
        }
    }

    public final void LIZJ(final int i, final Activity activity, final Aweme aweme, final InterfaceC20725015wb interfaceC20725015wb, final InterfaceC20725615wh interfaceC20725615wh, final C20726215wn c20726215wn, final String str, final List list, final boolean z, final boolean z2) {
        UGPermissionsCert.LIZ.getClass();
        UGFileUtilsKt.doWithStoragePermission(activity, UGPermissionsCert.LJIIJJI, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper$downPics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                MainThreadExecutor mainThreadExecutor = MainThreadExecutor.INSTANCE;
                final DownloadMutiPicHelper downloadMutiPicHelper = this.this$0;
                final Activity activity2 = activity;
                final Aweme aweme2 = aweme;
                final int i2 = i;
                final String str2 = str;
                final C20726215wn c20726215wn2 = c20726215wn;
                final List<ImageUrlStruct> list2 = list;
                final boolean z3 = z;
                final InterfaceC20725615wh interfaceC20725615wh2 = interfaceC20725615wh;
                final InterfaceC20725015wb interfaceC20725015wb2 = interfaceC20725015wb;
                final boolean z4 = z2;
                mainThreadExecutor.LIZ(500L, new Runnable() { // from class: X.15wc
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.ref.WeakReference] */
                    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object, java.lang.String] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        String curUserId;
                        Disposable disposableSubscribe;
                        InterfaceC20726015wl c20733415xx;
                        final DownloadMutiPicHelper downloadMutiPicHelper2 = downloadMutiPicHelper;
                        Activity context = activity2;
                        final Aweme aweme3 = aweme2;
                        int i3 = i2;
                        final String str3 = str2;
                        C20726215wn c20726215wn3 = c20726215wn2;
                        final List<ImageUrlStruct> list3 = list2;
                        boolean z5 = z3;
                        InterfaceC20725615wh interfaceC20725615wh3 = interfaceC20725615wh2;
                        InterfaceC20725015wb interfaceC20725015wb3 = interfaceC20725015wb2;
                        boolean z6 = z4;
                        downloadMutiPicHelper2.getClass();
                        ToolsLogUtil.i(C20726415wp.LIZIZ, "downLoad start");
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = new WeakReference(context);
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        ?? string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        objectRef2.element = string;
                        Ref.LongRef longRef = new Ref.LongRef();
                        longRef.element = System.currentTimeMillis();
                        Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = 8;
                        Ref.IntRef intRef2 = new Ref.IntRef();
                        final ALambdaS235S0300000_12 aLambdaS235S0300000_12 = new ALambdaS235S0300000_12(intRef2, (Ref.IntRef) interfaceC20725015wb3, (InterfaceC20725015wb) objectRef, (Ref.ObjectRef<WeakReference<Activity>>) 27);
                        if (!Intrinsics.areEqual(((LinkedHashMap) downloadMutiPicHelper2.LJ).get("download_select_type"), "save_as_livephoto")) {
                            disposableSubscribe = null;
                            curUserId = null;
                        } else {
                            Observable<Long> observableSubscribeOn = Observable.interval(50L, TimeUnit.MILLISECONDS).observeOn(Schedulers.io()).subscribeOn(AndroidSchedulers.mainThread());
                            AConsumerS129S0100000_42 aConsumerS129S0100000_42 = new AConsumerS129S0100000_42((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper$mockDownloadProgressForLive$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                                    aLambdaS235S0300000_12.invoke(Integer.valueOf(Math.min(98, (int) l.longValue())));
                                    return Unit.INSTANCE;
                                }
                            }, 50);
                            final Function0 function0 = null;
                            AConsumerS129S0100000_42 aConsumerS129S0100000_422 = new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper$mockDownloadProgressForLive$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    Function0<Unit> function02 = function0;
                                    if (function02 != null) {
                                        function02.invoke();
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, 50);
                            curUserId = null;
                            disposableSubscribe = observableSubscribeOn.subscribe(aConsumerS129S0100000_42, aConsumerS129S0100000_422, new AActionS601S0100000_42(null, 2));
                        }
                        if (interfaceC20725015wb3 != null) {
                            interfaceC20725015wb3.LIZJ(intRef2.element, (Activity) ((Reference) objectRef.element).get());
                        }
                        if (z5 && interfaceC20725015wb3 != null) {
                            final Disposable disposable = disposableSubscribe;
                            aweme3 = aweme3;
                            str3 = str3;
                            interfaceC20725015wb3.LIZIZ((Activity) ((Reference) objectRef.element).get(), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper$downLoad$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    Disposable disposable2;
                                    Disposable disposable3 = disposable;
                                    if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = disposable) != null) {
                                        disposable2.dispose();
                                    }
                                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                    eventMapBuilder.appendParam("pic_cnt", list3.size());
                                    eventMapBuilder.appendParam("aweme_type", aweme3.getAwemeType());
                                    eventMapBuilder.appendParam("enter_from", str3);
                                    eventMapBuilder.appendParam("group_id", aweme3.getGroupIdForMob());
                                    eventMapBuilder.appendParam("download_method", downloadMutiPicHelper2.LIZLLL);
                                    eventMapBuilder.appendParam("is_downloading", 1);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("download_cancel", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper$downLoad$1", "invoke", "()V", "0");
                                    downloadMutiPicHelper2.LIZJ.LIZ();
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("pic_cnt", list3.size());
                        eventMapBuilder.appendParam("enter_from", str3);
                        eventMapBuilder.appendParam("group_id", aweme3.getGroupIdForMob());
                        eventMapBuilder.appendParam("aweme_type", aweme3.getAwemeType());
                        eventMapBuilder.appendParam("download_method", downloadMutiPicHelper2.LIZLLL);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_process_popup_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "downLoad", "(Landroid/app/Activity;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;Lcom/ss/android/ugc/aweme/share/download/TaskConfig;Ljava/util/List;ZLcom/ss/android/ugc/aweme/share/download/ItaskPackageListener;Lcom/ss/android/ugc/aweme/share/download/IDialogListener;Z)V", "0");
                        Aweme aweme4 = aweme3;
                        C20725215wd c20725215wd = new C20725215wd(list3, aweme3, str3, downloadMutiPicHelper2, intRef, disposableSubscribe, interfaceC20725615wh3, interfaceC20725015wb3, objectRef, longRef, objectRef2, i3, c20726215wn3, z6, intRef2);
                        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                        eventMapBuilder2.appendParam("pic_cnt", list3.size());
                        eventMapBuilder2.appendParam("start_download", longRef.element);
                        eventMapBuilder2.appendParam("aweme_type", aweme4.getAwemeType());
                        eventMapBuilder2.appendParam("is_server_watermark", 1);
                        eventMapBuilder2.appendParam("is_self_video", Boolean.valueOf(C21629519e6.LJJJJLL(aweme4)));
                        eventMapBuilder2.appendParam("download_method", downloadMutiPicHelper2.LIZLLL);
                        eventMapBuilder2.appendParam("enter_from", str3);
                        eventMapBuilder2.appendParam("download_id", (String) objectRef2.element);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_start", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "downLoad", "(Landroid/app/Activity;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;Lcom/ss/android/ugc/aweme/share/download/TaskConfig;Ljava/util/List;ZLcom/ss/android/ugc/aweme/share/download/ItaskPackageListener;Lcom/ss/android/ugc/aweme/share/download/IDialogListener;Z)V", "0");
                        String authorUid = aweme4.getAuthorUid();
                        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                        if (iAccountUserServiceUserService != null) {
                            curUserId = iAccountUserServiceUserService.getCurUserId();
                        }
                        c20726215wn3.LJFF = TextUtils.equals(authorUid, curUserId);
                        C20726115wm c20726115wm = downloadMutiPicHelper2.LIZJ;
                        c20726115wm.getClass();
                        Intrinsics.checkNotNullParameter(context, "context");
                        int i4 = c20726215wn3.LIZ;
                        if (i4 != 0 && i4 == 1) {
                            c20733415xx = new C20733415xx();
                        } else {
                            c20733415xx = new InterfaceC20726015wl() { // from class: X.15wi
                                @Override // X.InterfaceC20726015wl
                                public final void LIZ(Context context2, List urlModels, C20726215wn taskConfig, C20725215wd c20725215wd2, Aweme aweme5) {
                                    Intrinsics.checkNotNullParameter(context2, "context");
                                    Intrinsics.checkNotNullParameter(urlModels, "urlModels");
                                    Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
                                    Intrinsics.checkNotNullParameter(aweme5, "aweme");
                                }

                                @Override // X.InterfaceC20726015wl
                                public final void finish() {
                                }

                                @Override // X.InterfaceC20726015wl
                                public final void stopTask() {
                                }
                            };
                        }
                        c20726115wm.LIZ = c20733415xx;
                        c20733415xx.LIZ(context, list3, c20726215wn3, c20725215wd, aweme4);
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }
}
