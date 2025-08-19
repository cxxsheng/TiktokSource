package kotlin.jvm.internal;

import X.C1029620cn7;
import X.C1029680cnD;
import X.C1057070dVO;
import X.C1069070dok;
import X.C1092190eQ2;
import X.C1214150hak;
import X.C1897280zMZ;
import X.C2396821IlR;
import X.C319350CXa;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.api.address.IResultCallback;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.page.CommentPageModule;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.UpdateFailReason;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class ALambdaS34S0500000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0500000_24 aLambdaS34S0500000_24, Object obj) {
        C1057070dVO c1057070dVO;
        FragmentActivity fragmentActivity;
        CommentNestedLayout commentNestedLayout;
        CommentNestedLayout commentNestedLayout2;
        CommentPageModule commentPageModule = (CommentPageModule) aLambdaS34S0500000_24.l4;
        if (commentPageModule.l) {
            commentPageModule.l = false;
        } else {
            C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
            if (!c2396821IlR.LJIILJJIL() && (fragmentActivity = (c1057070dVO = commentPageModule.e).LIZJ) != null && !c1057070dVO.LJ && (commentNestedLayout = commentPageModule.g) != null && commentNestedLayout.LJIILL() && commentPageModule.e.LIZ() && c2396821IlR.LIZIZ(fragmentActivity)) {
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJIIJJI(fragmentActivity);
                if ((IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || c2396821IlR.LJJ()) && (commentNestedLayout2 = commentPageModule.g) != null) {
                    commentNestedLayout2.LJIJ();
                }
            }
            CommentOrientationViewModel commentOrientationViewModel = ((CommentPageModule) aLambdaS34S0500000_24.l4).j;
            if (commentOrientationViewModel != null) {
                commentOrientationViewModel.jl1((FragmentActivity) aLambdaS34S0500000_24.l0, (CommentNestedLayout) aLambdaS34S0500000_24.l2, (ViewGroup) aLambdaS34S0500000_24.l1, (View) aLambdaS34S0500000_24.l3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S0500000_24 aLambdaS34S0500000_24, Object obj) {
        JSONObject jSONObject;
        final C319350CXa data = (C319350CXa) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.foo.ecf2", "gaddlbs", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(data.LIZ())) {
            jSONObject = new JSONObject(data.LIZ());
        } else {
            jSONObject = (JSONObject) aLambdaS34S0500000_24.l0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get store list addressFromLBS ");
        sb.append(jSONObject);
        ALog.d("ECFoodTakeoutAnchorCache", StringBuilderCache.release(sb));
        if (jSONObject != null) {
            final View view = (View) aLambdaS34S0500000_24.l2;
            final Aweme aweme = (Aweme) aLambdaS34S0500000_24.l1;
            final Function0 function0 = (Function0) aLambdaS34S0500000_24.l4;
            final Function2 function2 = (Function2) aLambdaS34S0500000_24.l3;
            IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
            if (iAddressService != null) {
                iAddressService.setAddress(jSONObject, 1, true, new IResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.ECFoodTakeoutAnchorCache$setAddressAndUpdateAnchor$2
                    @Override // com.bytedance.android.shopping.api.address.IResultCallback
                    public final void onSuccess(JSONObject jSONObject2) {
                        ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
                        final View view2 = view;
                        final C319350CXa c319350CXa = data;
                        final Aweme aweme2 = aweme;
                        final Function0<Unit> function02 = function0;
                        final Function2<UpdateFailReason, String, Unit> function22 = function2;
                        defaultExecutor.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.ECFoodTakeoutAnchorCache$setAddressAndUpdateAnchor$2$onSuccess$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                JSONObject jSONObject3;
                                C1029620cn7 c1029620cn7;
                                String strLIZIZ;
                                String strLIZ;
                                String title;
                                String strLIZ2;
                                String str;
                                String aid;
                                AnchorInfo anchorInfo;
                                AddressResult address$default;
                                IAddressService iAddressService2 = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
                                String authorUid = null;
                                if (iAddressService2 != null && (address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService2, view2, null, 2, 2, null)) != null) {
                                    jSONObject3 = address$default.toJSONObject(true, null, null);
                                } else {
                                    jSONObject3 = null;
                                }
                                List<C1029620cn7> listLIZIZ = c319350CXa.LIZIZ();
                                if (listLIZIZ != null) {
                                    c1029620cn7 = (C1029620cn7) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ);
                                } else {
                                    c1029620cn7 = null;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("address from lbs, setAddress success; storeId  ");
                                if (c1029620cn7 != null) {
                                    strLIZIZ = c1029620cn7.LIZIZ();
                                } else {
                                    strLIZIZ = null;
                                }
                                sb2.append(strLIZIZ);
                                sb2.append(" shopId ");
                                if (c1029620cn7 != null) {
                                    strLIZ = c1029620cn7.LIZ();
                                } else {
                                    strLIZ = null;
                                }
                                sb2.append(strLIZ);
                                ALog.i("ECFoodTakeoutAnchorCache", StringBuilderCache.release(sb2));
                                if (c1029620cn7 != null) {
                                    int type = AnchorBusinessType.EC_FOOD_TAKEOUT_ANCHOR.getTYPE();
                                    String strValueOf = String.valueOf(jSONObject3);
                                    Aweme aweme3 = aweme2;
                                    if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null) {
                                        title = anchorInfo.getTitle();
                                    } else {
                                        title = null;
                                    }
                                    String strLIZ3 = c1029620cn7.LIZ();
                                    String strLIZIZ2 = c1029620cn7.LIZIZ();
                                    C1029680cnD c1029680cnDLIZJ = c1029620cn7.LIZJ();
                                    if (c1029680cnDLIZJ != null) {
                                        strLIZ2 = c1029680cnDLIZJ.LIZ();
                                    } else {
                                        strLIZ2 = null;
                                    }
                                    if (c1029620cn7.LIZLLL()) {
                                        str = ProfileManager.VERSION;
                                    } else {
                                        str = "0";
                                    }
                                    Aweme aweme4 = aweme2;
                                    if (aweme4 != null) {
                                        aid = aweme4.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    Aweme aweme5 = aweme2;
                                    if (aweme5 != null) {
                                        authorUid = aweme5.getAuthorUid();
                                    }
                                    ECFoodTakeoutAnchorCache.LIZIZ(type, strValueOf, title, strLIZ3, strLIZIZ2, strLIZ2, str, aid, authorUid, new ALambdaS247S0300000_24(aweme2, (Aweme) function02, (Function0<Unit>) function22, (Function2<? super UpdateFailReason, ? super String, Unit>) 23), new ALambdaS961S0100000_24(function22, (Function2<? super UpdateFailReason, ? super String, Unit>) 36));
                                }
                            }
                        });
                    }

                    @Override // com.bytedance.android.shopping.api.address.IResultCallback
                    public final void onFailed(int i, String str) {
                        function2.invoke(UpdateFailReason.ADDRESS_UPDATE_SDK_FAIL, "");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("address from lbs, setAddress failed, fail msg ");
                        sb2.append(str);
                        ALog.e("ECFoodTakeoutAnchorCache", StringBuilderCache.release(sb2));
                    }
                }, null);
            }
        } else {
            ((Function2) aLambdaS34S0500000_24.l3).invoke(UpdateFailReason.ADDRESS_FROM_LBS_INVALID, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS34S0500000_24 aLambdaS34S0500000_24, Object obj) {
        String strLIZ;
        JSONObject jSONObject;
        final C319350CXa it = (C319350CXa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            strLIZ = it.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.ins4.InstantAnchorInfoCache$getAddressFromSDK$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try set sdk address, exception occurs ");
            sb.append(e);
            ALog.e("InstantAnchorInfoCache", StringBuilderCache.release(sb));
            EnsureManager.ensureNotReachHere(e);
        }
        if (strLIZ != null) {
            jSONObject = new JSONObject(strLIZ);
        } else {
            jSONObject = (JSONObject) aLambdaS34S0500000_24.l0;
            ALog.e("InstantAnchorInfoCache", "try set sdk address, addressFromLBS is null, use sdk address");
            if (jSONObject == null) {
                ALog.e("InstantAnchorInfoCache", "address from recommend, setAddress failed, addressFromLBS is null");
                Function0 function0 = (Function0) aLambdaS34S0500000_24.l3;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            return Unit.INSTANCE;
        }
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService != null) {
            final View view = (View) aLambdaS34S0500000_24.l2;
            final Aweme aweme = (Aweme) aLambdaS34S0500000_24.l1;
            final Function0 function02 = (Function0) aLambdaS34S0500000_24.l3;
            final Function0 function03 = (Function0) aLambdaS34S0500000_24.l4;
            iAddressService.setAddress(jSONObject, 1, true, new IResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.InstantAnchorInfoCache$getAddressFromSDK$1$1
                @Override // com.bytedance.android.shopping.api.address.IResultCallback
                public final void onSuccess(JSONObject jSONObject2) {
                    ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
                    final View view2 = view;
                    final C319350CXa c319350CXa = it;
                    final Aweme aweme2 = aweme;
                    final Function0<Unit> function04 = function02;
                    final Function0<Unit> function05 = function03;
                    defaultExecutor.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.InstantAnchorInfoCache$getAddressFromSDK$1$1$onSuccess$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            JSONObject jSONObject3;
                            C1029620cn7 c1029620cn7;
                            String title;
                            String strLIZ2;
                            String aid;
                            String str;
                            AnchorInfo anchorInfo;
                            AddressResult address$default;
                            ALog.i("InstantAnchorInfoCache", "address from lbs, setAddress success");
                            IAddressService iAddressService2 = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
                            String authorUid = null;
                            if (iAddressService2 != null && (address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService2, view2, null, 2, 2, null)) != null) {
                                jSONObject3 = address$default.toJSONObject(true, null, null);
                            } else {
                                jSONObject3 = null;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("session address is ");
                            sb2.append(jSONObject3);
                            ALog.i("InstantAnchorInfoCache", StringBuilderCache.release(sb2));
                            List<C1029620cn7> listLIZIZ = c319350CXa.LIZIZ();
                            if (listLIZIZ != null && (c1029620cn7 = (C1029620cn7) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
                                Aweme aweme3 = aweme2;
                                Function0<Unit> function06 = function04;
                                Function0<Unit> function07 = function05;
                                int type = AnchorBusinessType.EC_INSTANT_ANCHOR.getTYPE();
                                if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null) {
                                    title = anchorInfo.getTitle();
                                } else {
                                    title = null;
                                }
                                String strValueOf = String.valueOf(jSONObject3);
                                String strLIZ3 = c1029620cn7.LIZ();
                                String strLIZIZ = c1029620cn7.LIZIZ();
                                C1029680cnD c1029680cnDLIZJ = c1029620cn7.LIZJ();
                                if (c1029680cnDLIZJ != null) {
                                    strLIZ2 = c1029680cnDLIZJ.LIZ();
                                } else {
                                    strLIZ2 = null;
                                }
                                if (aweme3 != null) {
                                    aid = aweme3.getAid();
                                } else {
                                    aid = null;
                                }
                                if (c1029620cn7.LIZLLL()) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "0";
                                }
                                if (aweme3 != null) {
                                    authorUid = aweme3.getAuthorUid();
                                }
                                InstantAnchorInfoCache.LIZIZ(type, strValueOf, title, strLIZ3, strLIZIZ, strLIZ2, str, aid, authorUid, new ALambdaS247S0300000_24(aweme3, (Aweme) function06, function07, (Function0<Unit>) 25), function06);
                            }
                        }
                    });
                }

                @Override // com.bytedance.android.shopping.api.address.IResultCallback
                public final void onFailed(int i, String str) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("address from lbs, setAddress failed, fail msg ");
                    sb2.append(str);
                    ALog.e("InstantAnchorInfoCache", StringBuilderCache.release(sb2));
                }
            }, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS34S0500000_24 aLambdaS34S0500000_24, Object obj) {
        Dialog dialog;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download isSucess ");
        sb.append(zBooleanValue);
        CrashlyticsWrapper.log("LoopHelper", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((C1092190eQ2) aLambdaS34S0500000_24.l4).LIZ = 5;
            ((ShareQrCodeParams) aLambdaS34S0500000_24.l2).LJIJ((SharePackage) aLambdaS34S0500000_24.l3, "image_icon");
            Toast toast = DuxToast.lastShownToast.get();
            if (toast != null) {
                toast.cancel();
            }
            ShareQrCodeParams params = (ShareQrCodeParams) aLambdaS34S0500000_24.l2;
            SharePackage sharePackage = (SharePackage) aLambdaS34S0500000_24.l3;
            ShareQrcodeConfig config = (ShareQrcodeConfig) aLambdaS34S0500000_24.l0;
            C1069070dok model = (C1069070dok) aLambdaS34S0500000_24.l1;
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(model, "model");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("downloadSuccess params ");
            sb2.append(params);
            CrashlyticsWrapper.log("LoopHelper", StringBuilderCache.release(sb2));
            DuxToast.showToast(((ShareQrcodeConfig) aLambdaS34S0500000_24.l0).getContext(), "保存成功，快去分享吧～", (Drawable) null);
        } else {
            ((C1092190eQ2) aLambdaS34S0500000_24.l4).LIZ = 3;
            if (UGFileUtilsKt.checkPermission() && (dialog = ((C1069070dok) aLambdaS34S0500000_24.l1).e) != null) {
                dialog.dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS34S0500000_24 aLambdaS34S0500000_24, Object obj) {
        boolean z;
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        Float fValueOf = null;
        if (((LPPControlSpeedModule) aLambdaS34S0500000_24.l4).LJJJJLI((Context) aLambdaS34S0500000_24.l0)) {
            fValueOf = Float.valueOf(1.15f);
        }
        Context context = (Context) aLambdaS34S0500000_24.l0;
        LongPressPanelParams.Companion.StyleMode.DarkMode darkMode = ((LPPControlSpeedModule) aLambdaS34S0500000_24.l4).LJIL().H0.LIZIZ;
        LongPressPanelParams.Companion.StyleMode.DarkMode darkMode2 = LongPressPanelParams.Companion.StyleMode.DarkMode.DARK;
        int iIntValue = 1;
        if (darkMode == darkMode2) {
            z = true;
        } else {
            z = false;
        }
        final C1897280zMZ c1897280zMZ = new C1897280zMZ(context, fValueOf, z);
        LPPControlSpeedModule lPPControlSpeedModule = (LPPControlSpeedModule) aLambdaS34S0500000_24.l4;
        if (lPPControlSpeedModule.LJIL().H0.LIZIZ == darkMode2 && lPPControlSpeedModule.LJIL().H0.LIZIZ()) {
            c1897280zMZ.LIZIZ(AFLambdaS353S0000000_1.get$arr$(243));
            c1897280zMZ.LIZ(AFLambdaS378S0000000_20.get$arr$(128));
            c1897280zMZ.LIZJ(AFLambdaS378S0000000_20.get$arr$(129));
        }
        LPPControlSpeedModule lPPControlSpeedModule2 = (LPPControlSpeedModule) aLambdaS34S0500000_24.l4;
        Context context2 = (Context) aLambdaS34S0500000_24.l0;
        ViewGroup viewGroup = (ViewGroup) aLambdaS34S0500000_24.l2;
        lPPControlSpeedModule2.getClass();
        if (viewGroup != null) {
            C1214150hak.LIZIZ(viewGroup);
            C1214150hak.LIZJ(viewGroup);
            viewGroup.getPaddingLeft();
            viewGroup.getPaddingRight();
        }
        ScreenUtils.getFixedScreenWidth(context2);
        c1897280zMZ.setVisibility(4);
        customTail.addView(c1897280zMZ);
        final LPPControlSpeedModule lPPControlSpeedModule3 = (LPPControlSpeedModule) aLambdaS34S0500000_24.l4;
        final LongPressPanelCommonItemView longPressPanelCommonItemView = (LongPressPanelCommonItemView) aLambdaS34S0500000_24.l3;
        final Context context3 = (Context) aLambdaS34S0500000_24.l0;
        TimonTransmit.android_view_View_post(c1897280zMZ, new Runnable() { // from class: X.0eNh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LPPControlSpeedModule lPPControlSpeedModule4 = lPPControlSpeedModule3;
                C1897280zMZ c1897280zMZ2 = c1897280zMZ;
                lPPControlSpeedModule4.LJJJJL(context3, longPressPanelCommonItemView.getWidth(), c1897280zMZ2);
                c1897280zMZ.setVisibility(0);
            }
        });
        c1897280zMZ.setWidthChangeListener(new ALambdaS143S0400000_24((LPPControlSpeedModule) aLambdaS34S0500000_24.l4, c1897280zMZ, (LongPressPanelCommonItemView) aLambdaS34S0500000_24.l3, (Context) aLambdaS34S0500000_24.l0, 1));
        LPPControlSpeedModule lPPControlSpeedModule4 = (LPPControlSpeedModule) aLambdaS34S0500000_24.l4;
        List<Float> list = LPPControlSpeedModule.j;
        Integer numValueOf = Integer.valueOf(LPPControlSpeedModule.LJJIL(lPPControlSpeedModule4.LJJIZ(), list));
        int iIntValue2 = numValueOf.intValue();
        if (iIntValue2 >= 0 && iIntValue2 < list.size()) {
            iIntValue = numValueOf.intValue();
        }
        c1897280zMZ.LIZLLL((List) ((Ref.ObjectRef) aLambdaS34S0500000_24.l1).element, iIntValue, new ALambdaS247S0300000_24((LPPControlSpeedModule) aLambdaS34S0500000_24.l4, (Context) aLambdaS34S0500000_24.l0, (LongPressPanelCommonItemView) aLambdaS34S0500000_24.l3, 32));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0500000_24(C1092190eQ2 c1092190eQ2, ShareQrCodeParams shareQrCodeParams, SharePackage sharePackage, ShareQrcodeConfig shareQrcodeConfig, C1069070dok c1069070dok, int i) {
        super(1);
        this.$t = i;
        this.l4 = c1092190eQ2;
        this.l2 = shareQrCodeParams;
        this.l3 = sharePackage;
        this.l0 = shareQrcodeConfig;
        this.l1 = c1069070dok;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S0500000_24(LPPControlSpeedModule lPPControlSpeedModule, LPPControlSpeedModule lPPControlSpeedModule2, Context context, ViewGroup viewGroup, Ref.ObjectRef<List<String>> objectRef, LongPressPanelCommonItemView longPressPanelCommonItemView) {
        super(1);
        this.$t = longPressPanelCommonItemView;
        this.l4 = lPPControlSpeedModule;
        this.l0 = lPPControlSpeedModule2;
        this.l2 = context;
        this.l1 = viewGroup;
        this.l3 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S0500000_24(JSONObject jSONObject, JSONObject jSONObject2, View view, Aweme aweme, Function0<Unit> function0, Function2<? super UpdateFailReason, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = jSONObject;
        this.l2 = jSONObject2;
        this.l1 = view;
        this.l4 = aweme;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S0500000_24(Function0 function0, Function0<Unit> function02, JSONObject jSONObject, View view, Aweme aweme, Function0<Unit> function03) {
        super(1);
        this.$t = function03;
        this.l3 = function0;
        this.l0 = function02;
        this.l2 = jSONObject;
        this.l1 = view;
        this.l4 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0500000_24(CommentPageModule commentPageModule, FragmentActivity fragmentActivity, CommentNestedLayout commentNestedLayout, ViewGroup viewGroup, View view, int i) {
        super(1);
        this.$t = i;
        this.l4 = commentPageModule;
        this.l0 = fragmentActivity;
        this.l2 = commentNestedLayout;
        this.l1 = viewGroup;
        this.l3 = view;
    }
}
