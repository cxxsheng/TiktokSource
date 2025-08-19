package com.ss.android.ugc.aweme.share.qrcode.view;

import X.AbstractC1844090xym;
import X.C1075350dys;
import X.C1082390eAE;
import X.C1082400eAF;
import X.C1082440eAJ;
import X.C1090320eN1;
import X.C1090390eN8;
import X.C1846420y2X;
import X.C1I11;
import X.C811450Vlc;
import X.C853520XTn;
import X.InterfaceC1034380cun;
import X.InterfaceC1090110eMg;
import X.InterfaceC1094340eTV;
import X.InterfaceC1094480eTj;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ui.behavior.LockableBottomSheetBehavior;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.im.share.api.postscriptpanel.SharePanelType;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ttm.player.MediaPlayer;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class CommonShareQrCodeDialog extends BottomSheetDialogFragment implements InterfaceC1094340eTV, InterfaceC1094480eTj {
    public RecyclerView actionRv;
    public final C1090390eN8 cb;
    public final ShareQrcodeConfig config;
    public BottomSheetDialog dialog;
    public final String filePath;
    public FrameLayout imContainer;
    public SharePackage imageSharePackage;
    public final Activity inContext;
    public Boolean isQrCodeHiding;
    public final Map<String, String> logExtras;
    public Observer<C1I11> mConfigurationObserver;
    public InterfaceC1090110eMg postscriptComponent;
    public FrameLayout postscriptContainer;
    public FrameLayout qrContainer;
    public ViewGroup rootView;
    public final SharePackage sharePackage;
    public FrameLayout shareQrContainer;
    public ViewGroup shareRoot;
    public final String shareType;
    public final int viewHeighgt;

    private final void adaptBigFontMode() {
    }

    @Override // X.InterfaceC1094340eTV
    public void anim(boolean z) {
    }

    @Override // X.InterfaceC1094340eTV
    public void setDismissListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final C1090390eN8 getCb() {
        return this.cb;
    }

    public final ShareQrcodeConfig getConfig() {
        return this.config;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final Activity getInContext() {
        return this.inContext;
    }

    public final Map<String, String> getLogExtras() {
        return this.logExtras;
    }

    public ViewGroup getRootView() {
        return this.rootView;
    }

    public final SharePackage getSharePackage() {
        return this.sharePackage;
    }

    public final String getShareType() {
        return this.shareType;
    }

    public final int getViewHeighgt() {
        return this.viewHeighgt;
    }

    private final void initListener() {
        ViewGroup viewGroup = this.shareRoot;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 3866));
        }
        BottomSheetDialog bottomSheetDialog = this.dialog;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04pa
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    InterfaceC1090110eMg interfaceC1090110eMg;
                    if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 4 || (interfaceC1090110eMg = this.a.postscriptComponent) == null || !interfaceC1090110eMg.onBackPressed()) {
                        return false;
                    }
                    return true;
                }
            });
        }
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        FrameLayout frameLayout = this.qrContainer;
        if (frameLayout != null) {
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.03jK
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    float height;
                    if (i2 == i6) {
                        return;
                    }
                    boolean z = true;
                    if (iRoundToInt - i2 <= 0) {
                        view.setScaleX(1.0f);
                        view.setScaleY(1.0f);
                        height = view.getHeight();
                    } else {
                        float height2 = 1 - ((r2 * 2) / view.getHeight());
                        view.setScaleX(height2);
                        view.setScaleY(height2);
                        height = view.getHeight() * height2;
                    }
                    if (height >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                        z = false;
                    }
                    if (Intrinsics.areEqual(Boolean.valueOf(z), this.isQrCodeHiding)) {
                        return;
                    }
                    this.isQrCodeHiding = Boolean.valueOf(z);
                    if (z) {
                        view.animate().setDuration(150L).alpha(0.0f).start();
                    } else {
                        view.animate().setDuration(150L).alpha(1.0f).start();
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        this.config.getQrShowInfo().setDismiss(true);
        C1090390eN8 c1090390eN8 = this.cb;
        if (c1090390eN8 != null) {
            c1090390eN8.LIZLLL();
        }
        super.dismiss();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.mConfigurationObserver;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
        this.mConfigurationObserver = null;
    }

    private final void initChannelList() {
        final List listListOf;
        RecyclerView recyclerView = this.actionRv;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView recyclerView2 = this.actionRv;
        if (recyclerView2 != null) {
            final int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(12);
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(iLJIIJ) { // from class: X.08kA
                public final int a;
                public final int b = -1;

                {
                    this.a = iLJIIJ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    int i;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getItemOffsets position ");
                    sb.append(childAdapterPosition);
                    sb.append(' ');
                    sb.append(childAdapterPosition);
                    CrashlyticsWrapper.log("ActionItemDecoration", StringBuilderCache.release(sb));
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (childAdapterPosition < itemCount - 1) {
                        outRect.right = this.a;
                    }
                    if (childAdapterPosition == 0 && (i = this.b) != -1) {
                        outRect.left = i;
                    }
                }
            });
        }
        if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJZ()) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1090320eN1(this.logExtras));
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new SheetAction[]{new SheetAction() { // from class: X.0eMz
                public static final /* synthetic */ int a = 0;

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final boolean badge() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final boolean dismissForDisableAction() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final boolean enable() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final int iconId() {
                    return R.drawable.__res_0x7f082aac;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final String key() {
                    return "im_group_share";
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final int labelId() {
                    return R.string.__res_0x7f1137f6;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final String labelText() {
                    return "";
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final int thinIconId() {
                    return R.drawable.__res_0x7f082aac;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void setLabel(TextView textView) {
                    C0M60.LIZ(this, textView);
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void onFirstVisibleToUser(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void onIconViewAttachedToWindow(ImageView iconView) {
                    Intrinsics.checkNotNullParameter(iconView, "iconView");
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void execute(Context context, SharePackage sharePackage) {
                    UrlModel urlModel;
                    String uri;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
                    if ((serializable instanceof UrlModel) && (urlModel = (UrlModel) serializable) != null && (uri = urlModel.getUri()) != null && uri.length() != 0) {
                        IExternalContactSelectPanelService contactSelectPanelService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactSelectPanelService();
                        ShowType showType = ShowType.SHORT_NEW;
                        ChatEnterParams chatEnterParams = new ChatEnterParams();
                        chatEnterParams.setEnterChatWithFloatMode(true);
                        contactSelectPanelService.enterChooseContactForFeedMore(context, sharePackage, null, null, null, null, null, showType, new ChooseMode.Button("分享"), false, false, null, null, null, true, true, chatEnterParams, false, null, false, false);
                        if (Intrinsics.areEqual(sharePackage.getExtras().getString("common_share_type"), "type_emoji")) {
                            C1090310eN0.LIZ(sharePackage, "chat_merge");
                            return;
                        } else {
                            if (!Intrinsics.areEqual(sharePackage.getExtras().getString("common_share_type"), "type_group")) {
                                return;
                            }
                            C1090310eN0.LIZIZ(sharePackage, "chat_merge");
                            return;
                        }
                    }
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getString(R.string.__res_0x7f1148bb), null, null, 0, false, null, false, 252, null);
                }
            }, new C1090320eN1(this.logExtras)});
        }
        RecyclerView recyclerView3 = this.actionRv;
        if (recyclerView3 != null) {
            final ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(this, 634);
            recyclerView3.setAdapter(new RecyclerView.Adapter<C1075350dys>(listListOf, aLambdaS908S0100000_24) { // from class: X.0dyr
                public final List<SheetAction> a;
                public final Function1<SheetAction, Unit> b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemViewType(int i) {
                    return 1;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(listListOf, "list");
                    Intrinsics.checkNotNullParameter(aLambdaS908S0100000_24, "onClickChannel");
                    this.a = listListOf;
                    this.b = aLambdaS908S0100000_24;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c2e, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1075350dys(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    boolean z;
                    int i2;
                    C1075350dys holder = (C1075350dys) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    SheetAction action = this.a.get(i);
                    holder.getClass();
                    Intrinsics.checkNotNullParameter(action, "action");
                    Drawable drawable = ContextCompat.getDrawable(holder.b.getContext(), action.iconId());
                    if (drawable != null) {
                        DrawableCompat.wrap(drawable);
                        drawable.mutate();
                        Context context = holder.b.getContext();
                        if (TiktokSkinHelper.isNightMode()) {
                            i2 = R.color.__res_0x7f060289;
                        } else {
                            i2 = R.color.__res_0x7f06028a;
                        }
                        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
                        holder.b.setImageDrawable(drawable);
                    }
                    holder.c.setText(action.labelId());
                    View itemView = holder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS4S0300000_2(itemView, holder, action, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                    if (PlatformAbility.LIZIZ.getShare().enableElderMode()) {
                        View view = holder.itemView;
                        if (view != null) {
                            C20647315k4.LIZLLL(view, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 105, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                        TextView textView = holder.c;
                        if (textView != null) {
                            C20647315k4.LIZJ(textView, Float.valueOf(18.0f));
                        }
                        View view2 = holder.d;
                        if (view2 != null) {
                            C20647315k4.LIZLLL(view2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            return;
                        }
                        return;
                    }
                    C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
                    float bigFontScale = c20647415k5.getBigFontScale();
                    if (bigFontScale == 1.15f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (!c20647415k5.LIZ()) {
                            View view3 = holder.itemView;
                            if (view3 != null) {
                                C20647315k4.LIZLLL(view3, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 92, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            }
                            View view4 = holder.d;
                            if (view4 != null) {
                                C20647315k4.LIZLLL(view4, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                        }
                        TextView textView2 = holder.c;
                        if (textView2 == null) {
                            return;
                        }
                        C20647315k4.LIZJ(textView2, Float.valueOf(14.0f));
                        return;
                    }
                    if (bigFontScale != 1.3f) {
                        return;
                    }
                    View view5 = holder.itemView;
                    if (view5 != null) {
                        C20647315k4.LIZLLL(view5, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                    }
                    TextView textView3 = holder.c;
                    if (textView3 != null) {
                        C20647315k4.LIZJ(textView3, Float.valueOf(15.0f));
                    }
                    View view6 = holder.d;
                    if (view6 == null) {
                        return;
                    }
                    C20647315k4.LIZLLL(view6, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
            });
        }
    }

    public final boolean isQrCodeReady() {
        if (StringExtKt.isNotNullOrEmpty(this.filePath) || this.config.getQrShowInfo().j) {
            return true;
        }
        if (this.config.LJI != null) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, getString(R.string.__res_0x7f11809a), null, null, 0, false, null, false, 252, null);
            return false;
        }
        DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV22, contextRequireContext2, getString(R.string.__res_0x7f1180f2), null, null, 0, false, null, false, 252, null);
        return false;
    }

    public void setRootView(ViewGroup viewGroup) {
        this.rootView = viewGroup;
    }

    @Override // X.InterfaceC1094480eTj
    public void updateImageFilePath(String str) {
        Bundle extras = this.imageSharePackage.getExtras();
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(str);
        extras.putSerializable("video_cover", urlModel);
        InterfaceC1090110eMg interfaceC1090110eMg = this.postscriptComponent;
        if (interfaceC1090110eMg != null) {
            interfaceC1090110eMg.LIZJ();
        }
    }

    private final void initDialog(View view) {
        View viewFindViewById;
        BottomSheetDialog bottomSheetDialog = this.dialog;
        CoordinatorLayout.LayoutParams layoutParams = null;
        if (bottomSheetDialog != null) {
            viewFindViewById = bottomSheetDialog.findViewById(R.id.ehu);
        } else {
            viewFindViewById = null;
        }
        Intrinsics.checkNotNull(viewFindViewById);
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
        if (layoutParams2 instanceof CoordinatorLayout.LayoutParams) {
            layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2;
        }
        if (layoutParams != null) {
            LockableBottomSheetBehavior lockableBottomSheetBehavior = new LockableBottomSheetBehavior();
            lockableBottomSheetBehavior.setState(3);
            lockableBottomSheetBehavior.setSkipCollapsed(true);
            lockableBottomSheetBehavior.a = true;
            layoutParams.setBehavior(lockableBottomSheetBehavior);
        }
        BottomSheetDialog bottomSheetDialog2 = this.dialog;
        if (bottomSheetDialog2 != null) {
            C811450Vlc.LIZ(bottomSheetDialog2, view, true, true);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.inContext, R.style.__res_0x7f120718);
        this.dialog = bottomSheetDialog;
        Window window2 = bottomSheetDialog.getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(51);
        }
        BottomSheetDialog bottomSheetDialog2 = this.dialog;
        if (bottomSheetDialog2 != null && (window = bottomSheetDialog2.getWindow()) != null) {
            C853520XTn.LJIILL(window);
        }
        BottomSheetDialog bottomSheetDialog3 = this.dialog;
        Intrinsics.checkNotNull(bottomSheetDialog3);
        return bottomSheetDialog3;
    }

    private final void initSharePanel(View view) {
        C1082440eAJ c1082440eAJ = new C1082440eAJ();
        c1082440eAJ.LIZ = this.imContainer;
        c1082440eAJ.LIZIZ = this;
        c1082440eAJ.LIZLLL = this.imageSharePackage;
        c1082440eAJ.LJI = true;
        c1082440eAJ.LJIIIIZZ = new InterfaceC1034380cun() { // from class: X.0eMt
            @Override // X.InterfaceC1034380cun
            public final void LIZ(List<IMContact> list) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZIZ(IMContact iMContact, boolean z) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZLLL(boolean z) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LJFF(IMContact iMContact, String str) {
            }

            @Override // X.InterfaceC1034380cun
            public final void onScrollStateChanged(int i) {
            }

            @Override // X.InterfaceC1034380cun
            public final void onCancelClick() {
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZJ(IMShareContactType itemType, IMContact iMContact) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
            }

            @Override // X.InterfaceC1034380cun
            public final void LJ(IMShareContactType itemType, IMContact iMContact) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                if (itemType == IMShareContactType.CONTACT) {
                    if (iMContact != null) {
                        IMProxy.get().getShareService().LJJIIJZLJL(this.LIZ.getSharePackage(), iMContact, "chat_head");
                        return;
                    }
                    return;
                }
                if (!C1081650e92.LIZ(itemType)) {
                    return;
                }
                IMProxy.get().getShareService().LJJIIJZLJL(this.LIZ.getSharePackage(), iMContact, "chat_merge");
                this.LIZ.dismiss();
            }
        };
        C1082400eAF c1082400eAF = new C1082400eAF();
        c1082400eAF.LIZIZ = true;
        c1082400eAF.LIZJ = true;
        C1082390eAE params = c1082400eAF.LIZ();
        Intrinsics.checkNotNullParameter(params, "params");
        c1082440eAJ.LJII = params;
        IMProxy.get().getShareService().LJFF(c1082440eAJ.LIZ());
        C1846420y2X c1846420y2X = new C1846420y2X();
        c1846420y2X.LJI = true;
        c1846420y2X.LIZ = this.postscriptContainer;
        SharePanelType scene = SharePanelType.SHARE_QRCODE_PANEL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        c1846420y2X.LJIIZILJ = scene;
        c1846420y2X.LIZIZ = this;
        c1846420y2X.LIZJ = this.imageSharePackage;
        c1846420y2X.LJIIIZ = new AbstractC1844090xym() { // from class: X.0eMu
            @Override // X.AbstractC1844090xym
            public final void LIZLLL() {
                this.LIZ.dismiss();
            }

            @Override // X.AbstractC1844090xym
            public final boolean LIZ(List<? extends IMContact> toIMContact) {
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                return this.LIZ.isQrCodeReady();
            }

            @Override // X.AbstractC1844090xym
            public final boolean LIZIZ(List<? extends IMContact> toIMContact) {
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                return this.LIZ.isQrCodeReady();
            }

            @Override // X.AbstractC1844090xym
            public final void LIZJ(List<? extends IMContact> toIMContact) {
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                this.LIZ.dismiss();
            }

            @Override // X.AbstractC1844090xym
            public final void LJ(boolean z) {
                int i;
                FrameLayout frameLayout = this.LIZ.postscriptContainer;
                if (frameLayout != null) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    frameLayout.setVisibility(i);
                }
            }
        };
        this.postscriptComponent = IMProxy.get().getShareService().LJII(c1846420y2X.LIZ());
        initChannelList();
    }

    private final void initView(View view) {
        this.shareRoot = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x5w);
        this.imContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1h);
        this.postscriptContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1i);
        this.actionRv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sr_);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1_);
        this.qrContainer = frameLayout;
        if (frameLayout != null) {
            frameLayout.addView(this.config.getDymModel().LIZ());
        }
        initSharePanel(view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initDialog(view);
        initView(view);
        initListener();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d18bb, viewGroup, false);
    }

    public CommonShareQrCodeDialog(Activity inContext, ShareQrcodeConfig config, int i, C1090390eN8 c1090390eN8, SharePackage sharePackage, String str, String shareType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        this.inContext = inContext;
        this.config = config;
        this.viewHeighgt = i;
        this.cb = c1090390eN8;
        this.sharePackage = sharePackage;
        this.filePath = str;
        this.shareType = shareType;
        this.logExtras = map;
        ImageSharePackage imageSharePackageLIZ = ImageSharePackage.a.LIZ(str == null ? "" : str, "GroupShareQrCodeDialog", "");
        imageSharePackageLIZ.getExtras().putBoolean("key_enable_fake_image_with_message", true);
        imageSharePackageLIZ.getExtras().putString("common_share_type", shareType);
        imageSharePackageLIZ.getExtras().putBoolean("key_no_read_external_storage", true);
        this.imageSharePackage = imageSharePackageLIZ;
    }
}
