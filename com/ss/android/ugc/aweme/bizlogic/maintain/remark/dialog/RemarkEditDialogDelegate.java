package com.ss.android.ugc.aweme.bizlogic.maintain.remark.dialog;

import X.C05NZ;
import X.C10XW;
import X.C1384205Nd;
import X.C19304810Xr;
import X.C19314110aW;
import X.C19343610fH;
import X.C1DCZ;
import X.C556160Lkp;
import X.InterfaceC19305110Xu;
import Y.ACListenerS259S0200000_38;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.BidiFormatter;
import android.text.Editable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogMobParams;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.api.RemarkApi;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.dialog.RemarkEditDialogDelegate;
import com.ss.android.ugc.aweme.common.LengthLimitTextWatcher;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS62S0100100_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class RemarkEditDialogDelegate {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final RemarkEditDialogConfig LIZ;
    public final RemarkEditDialogMobParams LIZIZ;
    public DuxAlertDialog LIZJ;
    public C1384205Nd LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public User LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;

    public final DuxAlertDialog LJFF() {
        DuxAlertDialog duxAlertDialog;
        this.LJIIL = true;
        if (!this.LJIIJJI && (duxAlertDialog = this.LIZJ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialog);
        }
        return this.LIZJ;
    }

    public final void LJI() {
        String str;
        String str2;
        if (StringExtKt.isNotNullOrEmpty(this.LJFF)) {
            return;
        }
        if (StringExtKt.isNotNullOrEmpty(this.LJI)) {
            str = this.LJI;
            str2 = "通讯录名称";
        } else if (StringExtKt.isNotNullOrEmpty(this.LJII)) {
            str = this.LJII;
            str2 = "对方的留言";
        } else {
            if (!StringExtKt.isNotNullOrEmpty(this.LJIIIIZZ)) {
                return;
            }
            str = this.LJIIIIZZ;
            str2 = "朋友申请";
        }
        if (str != null && !TextUtils.equals(str, this.LJ)) {
            C1384205Nd c1384205Nd = this.LIZLLL;
            if (c1384205Nd != null) {
                c1384205Nd.LJFF = str;
                DuxTextView duxTextView = c1384205Nd.LJ;
                if (duxTextView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append(": ");
                    sb.append(str);
                    duxTextView.setText(StringBuilderCache.release(sb));
                }
                ViewGroup viewGroup = c1384205Nd.LIZLLL;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                c1384205Nd.LJII = new ALambdaS869S0100000_38(this, 115);
            }
            LIZLLL("select_remark_suggestion", "show");
        }
    }

    public final void LIZIZ() {
        String nickname;
        String nickname2;
        String str = this.LJFF;
        this.LJ = str;
        String strSubstring = null;
        if (str == null) {
            this.LJIIIZ = null;
        } else if (str.length() == 0) {
            User user = this.LJIIJ;
            if (user != null) {
                nickname2 = user.getNickname();
            } else {
                nickname2 = null;
            }
            this.LJ = nickname2;
            this.LJIIIZ = null;
        } else {
            User user2 = this.LJIIJ;
            if (user2 != null && (nickname = user2.getNickname()) != null && (true ^ StringsKt__StringsKt.isBlank(nickname))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("名字：");
                sb.append(nickname);
                this.LJIIIZ = StringBuilderCache.release(sb);
            }
        }
        String str2 = this.LJ;
        if (str2 != null && str2.length() > 20) {
            String str3 = this.LJ;
            if (str3 != null) {
                strSubstring = str3.substring(0, 20);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            str2 = strSubstring;
        }
        String strUnicodeWrap = BidiFormatter.getInstance().unicodeWrap(str2);
        String str4 = "";
        if (strUnicodeWrap != null) {
            if (StringsKt__StringsKt.isBlank(strUnicodeWrap)) {
                strUnicodeWrap = "";
            }
            str4 = strUnicodeWrap;
        }
        this.LJ = str4;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("展示名称:");
        sb2.append(this.LJ);
        LIZJ(StringBuilderCache.release(sb2));
    }

    public static void LIZJ(String str) {
        ALog.i("RemarkEditDialogDelegate", str);
    }

    public static EditText LIZ(StyleController styleController) {
        if (styleController instanceof C1384205Nd) {
            return ((C1384205Nd) styleController).LIZIZ;
        }
        if (styleController instanceof C05NZ) {
            return ((C05NZ) styleController).LIZ;
        }
        return null;
    }

    public static void LJ(long j, boolean z) {
        int i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("cost", System.currentTimeMillis() - j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("user_mobile_key_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bizlogic.maintain.remark.dialog.RemarkEditDialogDelegate", "com.ss.android.ugc.aweme.bizlogic.maintain.remark.dialog.RemarkEditDialogDelegate", "mobRequestStatus", "(ZJ)V", "0");
    }

    public final void LIZLLL(String str, String str2) {
        String str3;
        InterfaceC19305110Xu interfaceC19305110XuRemarkNameService = RelationService.INSTANCE.remarkNameService();
        C10XW c10xw = new C10XW();
        c10xw.LIZIZ = this.LIZIZ.getEnterFrom();
        c10xw.LIZ = this.LJIIJ;
        c10xw.LIZJ = str2;
        c10xw.LIZLLL = str;
        c10xw.LJ = this.LIZIZ.getPreviousPage();
        c10xw.LJFF = this.LIZIZ.getEnterMethod();
        int i = 0;
        c10xw.LJI = false;
        if (StringExtKt.isNotNullOrEmpty(this.LJI)) {
            str3 = "contacts";
        } else if (StringExtKt.isNotNullOrEmpty(this.LJII)) {
            str3 = "notes";
        } else if (StringExtKt.isNotNullOrEmpty(this.LJIIIIZZ)) {
            str3 = "friend_application";
        } else {
            str3 = "";
        }
        c10xw.LJIIIZ = str3;
        C1DCZ.LIZIZ.LIZ().LJI(this.LJIIJ, "RemarkEditDialogDelegate");
        if (Intrinsics.areEqual(this.LIZIZ.getEnterFrom(), "others_personal_homepage") || Intrinsics.areEqual(this.LIZIZ.getEnterFrom(), "message_fans_private")) {
            c10xw.LJII = "friends";
        }
        if (StringExtKt.isNotNullOrEmpty(this.LJI)) {
            i = 1;
        }
        c10xw.LJIIIIZZ = Integer.valueOf(i);
        interfaceC19305110XuRemarkNameService.LJFF(new C19304810Xr(c10xw));
    }

    public RemarkEditDialogDelegate(RemarkEditDialogConfig editDialogConfig, RemarkEditDialogMobParams mobParams) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(editDialogConfig, "editDialogConfig");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = editDialogConfig;
        this.LIZIZ = mobParams;
        this.LJIIJ = editDialogConfig.getUser();
        this.LJI = editDialogConfig.getContactName();
        User user = this.LJIIJ;
        if (user != null) {
            this.LJFF = C556160Lkp.LIZ.LJJLI().LIZLLL(user);
        }
        if (editDialogConfig.getByManual() && ((str = this.LJI) == null || str.length() == 0)) {
            User user2 = editDialogConfig.getUser();
            if (user2 != null) {
                str2 = user2.mkey;
            } else {
                str2 = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                this.LJI = C19343610fH.LIZIZ.LJIILJJIL().LIZIZ(str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("local contact name: ");
                sb.append(this.LJI);
                LIZJ(StringBuilderCache.release(sb));
            } else {
                String str3 = this.LJFF;
                if (str3 == null || str3.length() == 0) {
                    this.LJIIJJI = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LIZJ("请求/aweme/v1/user/remark/tips/");
                    Lazy lazy = RemarkApi.LIZ;
                    User user3 = this.LJIIJ;
                    String uid = (user3 == null || (uid = user3.getUid()) == null) ? "" : uid;
                    String enterFrom = mobParams.getEnterFrom();
                    RemarkApi.LIZ(uid, new C19314110aW(true, enterFrom != null ? enterFrom : "")).timeout(RelationService.INSTANCE.abService().LJIILIIL(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS62S0100100_38(this, jCurrentTimeMillis, 0), 21), new AConsumerS125S0100000_38((Function1) new ALambdaS62S0100100_38(this, jCurrentTimeMillis, 1), 21));
                }
            }
        }
        LIZIZ();
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            final C1384205Nd c1384205Nd = new C1384205Nd(topActivity);
            this.LIZLLL = c1384205Nd;
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(topActivity);
            duxAlertDialogBuilder.title("设置备注");
            duxAlertDialogBuilder.body(c1384205Nd);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new ACListenerS259S0200000_38(this, c1384205Nd, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确认", new ACListenerS259S0200000_38(this, c1384205Nd, 3), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            if (StringUtilsKt.isNonNullOrEmpty(this.LJIIIZ)) {
                duxAlertDialogBuilder.message(this.LJIIIZ);
            }
            DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.10aL
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    this.a.LIZLLL(null, "show");
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "RemarkEditDialogDelegate$initDialog$dialog$4_onShow");
                    final RemarkEditDialogDelegate remarkEditDialogDelegate = this.a;
                    final C1384205Nd c1384205Nd2 = c1384205Nd;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.10aO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RemarkEditDialogDelegate remarkEditDialogDelegate2 = remarkEditDialogDelegate;
                            C1384205Nd c1384205Nd3 = c1384205Nd2;
                            remarkEditDialogDelegate2.getClass();
                            EditText editTextLIZ = RemarkEditDialogDelegate.LIZ(c1384205Nd3);
                            if (editTextLIZ != null) {
                                editTextLIZ.requestFocus();
                            }
                            RemarkEditDialogDelegate remarkEditDialogDelegate3 = remarkEditDialogDelegate;
                            C1384205Nd c1384205Nd4 = c1384205Nd2;
                            remarkEditDialogDelegate3.getClass();
                            C1220130hkO.LJ(2, RemarkEditDialogDelegate.LIZ(c1384205Nd4));
                        }
                    }, 200L);
                }
            };
            duxAlertDialogBuilder.getClass();
            duxAlertDialogBuilder.LIZIZ = onShowListener;
            duxAlertDialogBuilder.cancelable(true);
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            duxAlertDialogBuild.setCanceledOnTouchOutside(false);
            this.LIZJ = duxAlertDialogBuild;
            AppCompatImageView appCompatImageView = c1384205Nd.LIZJ;
            if (appCompatImageView != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, appCompatImageView, new ALambdaS511S0200000_38(this, c1384205Nd, 8));
            }
            final EditText editTextLIZ = LIZ(c1384205Nd);
            if (editTextLIZ != null) {
                editTextLIZ.setVisibility(0);
                editTextLIZ.setHint("请输入备注名");
                editTextLIZ.addTextChangedListener(new LengthLimitTextWatcher(editTextLIZ) { // from class: X.10aN
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable editable) {
                        AppCompatImageView appCompatImageView2;
                        boolean z;
                        RemarkEditDialogDelegate remarkEditDialogDelegate = this;
                        C1384205Nd c1384205Nd2 = c1384205Nd;
                        remarkEditDialogDelegate.getClass();
                        if (c1384205Nd2 instanceof C1384205Nd) {
                            appCompatImageView2 = c1384205Nd2.LIZJ;
                        } else if (!(c1384205Nd2 instanceof C05NZ)) {
                            return;
                        } else {
                            appCompatImageView2 = ((C05NZ) c1384205Nd2).LIZLLL;
                        }
                        if (appCompatImageView2 != null) {
                            if (editable != null && editable.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            ViewExtentionKt.LIZIZ(appCompatImageView2, !z);
                        }
                    }
                });
                editTextLIZ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DE000000"));
                editTextLIZ.setText(this.LJ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("length: ");
                sb2.append(editTextLIZ.length());
                LIZJ(StringBuilderCache.release(sb2));
                editTextLIZ.setSelection(editTextLIZ.length());
                editTextLIZ.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060192));
            }
            LJI();
        }
    }
}
