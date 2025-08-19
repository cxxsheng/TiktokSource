package com.ss.android.ugc.aweme.im.picker.rips.search;

import X.AbstractC1123630fEk;
import X.AbstractC1843740xyD;
import X.C0MRG;
import X.C1164204aD;
import X.C1220130hkO;
import X.C1435805cv;
import X.C1708080uRP;
import X.C174700f0;
import X.C1832830xgc;
import X.C1841180xu5;
import X.C1841530xue;
import X.C1841710xuw;
import X.C1842120xvb;
import X.C1842190xvi;
import X.C1842200xvj;
import X.C1842210xvk;
import X.C1843580xxx;
import X.InterfaceC1216840hf5;
import X.InterfaceC1728110uxi;
import X.InterfaceC1838030xp0;
import X.InterfaceC1838040xp1;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS1S0100001_2;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.ChangeType;
import com.ss.android.ugc.aweme.im.picker.params.SearchType;
import com.ss.android.ugc.aweme.im.picker.rips.bottom.BottomUIApi;
import com.ss.android.ugc.aweme.im.picker.rips.container.PanelApi;
import com.ss.android.ugc.aweme.im.picker.rips.container.root.PickerRootUIApi;
import com.ss.android.ugc.aweme.im.picker.rips.search.PickerSearchEditUI;
import com.ss.android.ugc.aweme.im.picker.rips.search.head.FixedSizeLinearLayoutManager;
import com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchBarApi;
import com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchLogicApi;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerCellStateServiceLogic;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerPageServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class PickerSearchEditUI extends RipsUI<NothingLogic, C1708080uRP> implements PickerSearchBarApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty bottomApi$delegate;
    public View bottomLine;
    public FrameLayout cancelAction;
    public TextView cancelActionTv;
    public ImageView clearBtn;
    public final Context context;
    public View endLine;
    public int headMaxWidthDefault;
    public RecyclerView headRecyclerView;
    public C1832830xgc keyBoardHelper;
    public C1842190xvi mAdapter;
    public final ReadOnlyProperty pageLogic$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final C1841180xu5 params;
    public final ReadOnlyProperty rootUIApi$delegate;
    public LinearLayout searchContent;
    public final long searchDelay;
    public EditText searchEt;
    public ImageView searchIcon;
    public final ReadOnlyProperty searchLogic$delegate;
    public C1843580xxx searchRender;
    public LinearLayout searchRoot;
    public final Runnable searchRunnable;
    public final ReadOnlyProperty stateLogic$delegate;
    public C1842210xvk styleConfig;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1749;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final int getMaxHeadWidth() {
        Integer num;
        C1842210xvk c1842210xvk = this.styleConfig;
        if (c1842210xvk != null && (num = c1842210xvk.LIZJ) != null) {
            return num.intValue();
        }
        return this.headMaxWidthDefault;
    }

    private final PickerPageServiceLogic getPageLogic() {
        return (PickerPageServiceLogic) this.pageLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final PickerRootUIApi getRootUIApi() {
        return (PickerRootUIApi) this.rootUIApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final void clearText() {
        EditText editText = this.searchEt;
        if (editText != null) {
            editText.setText("");
        }
    }

    public final BottomUIApi getBottomApi() {
        return (BottomUIApi) this.bottomApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final PickerSearchLogicApi getSearchLogic() {
        return (PickerSearchLogicApi) this.searchLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final PickerCellStateServiceLogic getStateLogic() {
        return (PickerCellStateServiceLogic) this.stateLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    private final boolean canShowCancel() {
        C1842210xvk c1842210xvk;
        C1843580xxx c1843580xxx = this.searchRender;
        if (c1843580xxx != null && c1843580xxx.LJFF && (c1842210xvk = this.styleConfig) != null && c1842210xvk.LJI) {
            return true;
        }
        return false;
    }

    private final void initBottomLineView() {
        C1843580xxx c1843580xxx = this.searchRender;
        if (c1843580xxx != null && c1843580xxx.LJI) {
            View view = this.bottomLine;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.bottomLine;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchBarApi
    public void reset() {
        EditText editText = this.searchEt;
        if (editText != null) {
            editText.clearFocus();
        }
        C1220130hkO.LIZJ(ContextExtKt.LIZ((Context) getInjectionAware().get(Context.class, null)), this.searchEt);
    }

    private final void initCancelAction() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2 = this.cancelAction;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        if (canShowCancel() && (frameLayout = this.cancelAction) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 2634));
        }
        TextView textView = this.cancelActionTv;
        if (textView != null) {
            textView.setTextColor(C0MRG.LIZIZ(this.params, this.context, R.color.TextPrimary));
        }
    }

    private final void initClearBtn() {
        ImageView imageView;
        C1435805cv.LIZJ(this.clearBtn, "删除");
        ImageView imageView2 = this.clearBtn;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 2635));
        }
        Drawable drawableLIZ = C0MRG.LIZ(this.params, this.context, R.drawable.im_ic_clear_keyword);
        if (drawableLIZ != null && (imageView = this.clearBtn) != null) {
            imageView.setBackground(drawableLIZ);
        }
    }

    private final void initSearchIcon() {
        C1843580xxx c1843580xxx = this.searchRender;
        Drawable drawable = null;
        if (c1843580xxx != null && c1843580xxx.LJ != null) {
            ImageView imageView = this.searchIcon;
            if (imageView != null) {
                if (c1843580xxx != null) {
                    drawable = c1843580xxx.LJ;
                }
                imageView.setBackground(drawable);
                return;
            }
            return;
        }
        ImageView imageView2 = this.searchIcon;
        if (imageView2 == null) {
            return;
        }
        imageView2.setBackground(C0MRG.LIZ(this.params, this.context, R.drawable.im_illu_s_magnifier_w1h1_business));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        C1832830xgc c1832830xgc = this.keyBoardHelper;
        if (c1832830xgc != null) {
            c1832830xgc.LIZIZ();
        }
        C1843580xxx c1843580xxx = this.searchRender;
        if (c1843580xxx != null && c1843580xxx.LJIIJ) {
            EditText editText = this.searchEt;
            if (editText != null) {
                editText.clearFocus();
            }
            C1220130hkO.LIZJ((Activity) getInjectionAware().get(Activity.class, null), this.searchEt);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerSearchEditUI.class, "searchLogic", "getSearchLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/search/result/PickerSearchLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PickerSearchEditUI.class, "stateLogic", "getStateLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerCellStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PickerSearchEditUI.class, "pageLogic", "getPageLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerPageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PickerSearchEditUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/picker/rips/container/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PickerSearchEditUI.class, "rootUIApi", "getRootUIApi()Lcom/ss/android/ugc/aweme/im/picker/rips/container/root/PickerRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PickerSearchEditUI.class, "bottomApi", "getBottomApi()Lcom/ss/android/ugc/aweme/im/picker/rips/bottom/BottomUIApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0xvi] */
    private final void initHeadListView() {
        C1841710xuw c1841710xuw;
        boolean z;
        C1841710xuw c1841710xuw2;
        C1843580xxx c1843580xxx = this.searchRender;
        if (c1843580xxx != null && (c1841710xuw = c1843580xxx.LJII) != null) {
            final C1842210xvk c1842210xvk = this.styleConfig;
            final ALambdaS509S0200000_36 aLambdaS509S0200000_36 = new ALambdaS509S0200000_36(c1841710xuw, this, 37);
            this.mAdapter = new AbstractC1843740xyD<C1842200xvj, C1842120xvb>(c1842210xvk, aLambdaS509S0200000_36) { // from class: X.0xvi
                public final C1842210xvk y;
                public final Function1<C1842120xvb, Unit> z;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(null);
                    Intrinsics.checkNotNullParameter(aLambdaS509S0200000_36, "onClickItem");
                    this.y = c1842210xvk;
                    this.z = aLambdaS509S0200000_36;
                }

                @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1bc8, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1842200xvj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y, this.z);
                }

                @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C1842200xvj c1842200xvj = (C1842200xvj) holder;
                    C1842120xvb item = getItem(i);
                    if (item == null) {
                        return;
                    }
                    c1842200xvj.getClass();
                    c1842200xvj.c = item;
                    ImFrescoHelper.LIZ(c1842200xvj.b, item.LIZLLL.getAvatar(), "PickerSearchHeadItemViewHolder");
                    View view = c1842200xvj.itemView;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(item.LIZLLL.getTitle());
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ba5));
                    view.setContentDescription(StringBuilderCache.release(sb));
                }
            };
            RecyclerView recyclerView = this.headRecyclerView;
            if (recyclerView != null) {
                Context context = recyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1843580xxx c1843580xxx2 = this.searchRender;
                if (c1843580xxx2 != null && (c1841710xuw2 = c1843580xxx2.LJII) != null) {
                    z = c1841710xuw2.LIZIZ;
                } else {
                    z = true;
                }
                FixedSizeLinearLayoutManager fixedSizeLinearLayoutManager = new FixedSizeLinearLayoutManager(context, z);
                fixedSizeLinearLayoutManager.a = getMaxHeadWidth();
                recyclerView.setLayoutManager(fixedSizeLinearLayoutManager);
                recyclerView.setAdapter(this.mAdapter);
                recyclerView.setHorizontalScrollBarEnabled(true);
                recyclerView.setScrollBarStyle(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
                recyclerView.setNestedScrollingEnabled(false);
            }
            RecyclerView recyclerView2 = this.headRecyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setBackground(c1841710xuw.LIZ);
                return;
            }
            return;
        }
        RecyclerView recyclerView3 = this.headRecyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setVisibility(8);
        }
    }

    private final void initKeyboardHelper() {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        Dialog dialog;
        Window window;
        EditText editText;
        C1832830xgc c1832830xgc;
        C1832830xgc c1832830xgc2 = new C1832830xgc();
        this.keyBoardHelper = c1832830xgc2;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        Intrinsics.checkNotNullParameter(context, "context");
        c1832830xgc2.LIZ = context;
        InterfaceC1838040xp1 interfaceC1838040xp1PickerContext = getRootUIApi().pickerContext();
        if (interfaceC1838040xp1PickerContext != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1PickerContext.LIZIZ()) != null && (dialog = interfaceC1838030xp0LIZIZ.dialog()) != null && (window = dialog.getWindow()) != null && (editText = this.searchEt) != null && (c1832830xgc = this.keyBoardHelper) != null) {
            c1832830xgc.LIZ(editText, window, new InterfaceC1216840hf5() { // from class: X.0xy2
                @Override // X.InterfaceC1216840hf5
                public final void onClosed() {
                    IMLog2.LJIIJ(IMModuleTag.PICKER, "KeyboardStateHelper onClosed ", null);
                    this.LIZ.playAnimatorKeyboard(false);
                    this.LIZ.getBottomApi().changeKeyboardPlaceHeight(0);
                }

                @Override // X.InterfaceC1216840hf5
                public final void onOpened(int i) {
                    IMModuleTag iMModuleTag = IMModuleTag.PICKER;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("KeyboardStateHelper onOpened keyboardHeight = ");
                    sb.append(i);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    this.LIZ.playAnimatorKeyboard(true);
                    this.LIZ.getBottomApi().changeKeyboardPlaceHeight(i);
                }
            });
        }
    }

    private final void initSearchEdit() {
        String str;
        EditText editText;
        C1843580xxx c1843580xxx = this.searchRender;
        if (c1843580xxx != null && (str = c1843580xxx.LIZLLL) != null && (editText = this.searchEt) != null) {
            editText.setHint(str);
        }
        EditText editText2 = this.searchEt;
        if (editText2 != null) {
            editText2.setTextColor(C0MRG.LIZIZ(this.params, this.context, R.color.TextPrimary));
        }
        EditText editText3 = this.searchEt;
        if (editText3 != null) {
            editText3.setHintTextColor(C0MRG.LIZIZ(this.params, this.context, R.color.__res_0x7f060187));
        }
        EditText editText4 = this.searchEt;
        if (editText4 != null) {
            editText4.setOnKeyListener(new View.OnKeyListener() { // from class: X.0xxw
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    RecyclerView recyclerView;
                    int itemCount;
                    int i2;
                    C1842120xvb item;
                    C1841710xuw c1841710xuw;
                    Editable text;
                    if (i != 66) {
                        if (i == 67 && keyEvent.getAction() == 0) {
                            EditText editText5 = this.a.searchEt;
                            if ((editText5 == null || (text = editText5.getText()) == null || text.length() == 0) && (recyclerView = this.a.headRecyclerView) != null && recyclerView.getChildCount() > 0) {
                                PickerSearchEditUI pickerSearchEditUI = this.a;
                                C1843580xxx c1843580xxx2 = pickerSearchEditUI.searchRender;
                                if (c1843580xxx2 != null && (c1841710xuw = c1843580xxx2.LJII) != null && c1841710xuw.LIZIZ) {
                                    i2 = 0;
                                } else {
                                    C1842190xvi c1842190xvi = pickerSearchEditUI.mAdapter;
                                    if (c1842190xvi != null) {
                                        itemCount = c1842190xvi.getItemCount();
                                    } else {
                                        itemCount = 0;
                                    }
                                    i2 = itemCount - 1;
                                }
                                C1842190xvi c1842190xvi2 = this.a.mAdapter;
                                if (c1842190xvi2 != null && (item = c1842190xvi2.getItem(i2)) != null) {
                                    RecyclerView recyclerView2 = this.a.headRecyclerView;
                                    if (recyclerView2 != null) {
                                        recyclerView2.scrollToPosition(i2);
                                    }
                                    PickerCellStateServiceLogic stateLogic = this.a.getStateLogic();
                                    stateLogic.getClass();
                                    if (item.LJ) {
                                        stateLogic.LJIIZILJ(CollectionsKt__CollectionsJVMKt.listOf(new C0MQ6(item, "deleteSelectMemberByKeyBoard", ChangeType.CHECK_STATE)));
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    this.a.reset();
                    return true;
                }
            });
        }
        EditText editText5 = this.searchEt;
        if (editText5 != null) {
            editText5.addTextChangedListener(new TextWatcher() { // from class: X.0xxy
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    PickerSearchEditUI pickerSearchEditUI = this.a;
                    EditText editText6 = pickerSearchEditUI.searchEt;
                    if (editText6 != null) {
                        TimonTransmit.android_view_View_removeCallbacks(editText6, pickerSearchEditUI.searchRunnable);
                    }
                    if (s.length() == 0) {
                        PickerSearchEditUI pickerSearchEditUI2 = this.a;
                        EditText editText7 = pickerSearchEditUI2.searchEt;
                        if (editText7 != null) {
                            TimonTransmit.android_view_View_post(editText7, pickerSearchEditUI2.searchRunnable);
                            return;
                        }
                        return;
                    }
                    PickerSearchEditUI pickerSearchEditUI3 = this.a;
                    EditText editText8 = pickerSearchEditUI3.searchEt;
                    if (editText8 == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_postDelayed(editText8, pickerSearchEditUI3.searchRunnable, pickerSearchEditUI3.searchDelay);
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    ImageView imageView;
                    ImageView imageView2;
                    ImageView imageView3;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (!TextUtils.isEmpty(s) && (imageView3 = this.a.clearBtn) != null && imageView3.getVisibility() == 8) {
                        ImageView imageView4 = this.a.clearBtn;
                        if (imageView4 != null) {
                            imageView4.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (!TextUtils.isEmpty(s) || (imageView = this.a.clearBtn) == null || imageView.getVisibility() != 0 || (imageView2 = this.a.clearBtn) == null) {
                        return;
                    }
                    imageView2.setVisibility(8);
                }
            });
        }
        EditText editText6 = this.searchEt;
        if (editText6 != null) {
            editText6.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0MR3
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.a.getSearchLogic().onEditFocusChange(z);
                }
            });
        }
    }

    private final void observeItemSelectHead() {
        C1843580xxx c1843580xxx = this.searchRender;
        if (c1843580xxx != null && c1843580xxx.LJII != null) {
            getStateLogic().h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1164204aD(new ALambdaS920S0100000_36(this, 222)));
            CommonExtKt.LIZ(getPageLogic().e, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AnonymousClass2(null));
        }
    }

    private final void initSearchBG() {
        C1842210xvk c1842210xvk;
        Drawable drawable;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        Drawable drawable2;
        LinearLayout linearLayout3;
        C1843580xxx c1843580xxx = this.searchRender;
        if (c1843580xxx != null && (drawable2 = c1843580xxx.LIZIZ) != null && (linearLayout3 = this.searchRoot) != null) {
            linearLayout3.setBackground(drawable2);
        }
        C1843580xxx c1843580xxx2 = this.searchRender;
        ViewGroup.LayoutParams layoutParams = null;
        if (((c1843580xxx2 != null && (drawable = c1843580xxx2.LIZJ) != null) || ((c1842210xvk = this.styleConfig) != null && (drawable = c1842210xvk.LJII) != null)) && (linearLayout2 = this.searchContent) != null) {
            linearLayout2.setBackground(drawable);
        }
        C1842210xvk c1842210xvk2 = this.styleConfig;
        if (c1842210xvk2 != null) {
            int i = c1842210xvk2.LIZ;
            LinearLayout linearLayout4 = this.searchRoot;
            if (linearLayout4 != null && (layoutParams = linearLayout4.getLayoutParams()) != null) {
                layoutParams.height = i;
            }
            LinearLayout linearLayout5 = this.searchRoot;
            if (linearLayout5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout5, layoutParams);
            }
        }
        C1842210xvk c1842210xvk3 = this.styleConfig;
        if (c1842210xvk3 != null) {
            if (c1842210xvk3.LIZIZ.size() == 4 && (linearLayout = this.searchRoot) != null) {
                linearLayout.setPadding(c1842210xvk3.LIZIZ.get(0).intValue(), c1842210xvk3.LIZIZ.get(1).intValue(), c1842210xvk3.LIZIZ.get(2).intValue(), c1842210xvk3.LIZIZ.get(3).intValue());
            }
            IMViewExtKt.LIZIZ(this.searchRoot, c1842210xvk3.LIZ);
        }
    }

    private final void initSearchStyle() {
        SearchType searchType;
        C1842210xvk c1842210xvk;
        EditText editText;
        C1843580xxx c1843580xxx = this.searchRender;
        if (c1843580xxx != null) {
            searchType = c1843580xxx.LIZ;
        } else {
            searchType = null;
        }
        if (searchType == SearchType.WIDEN) {
            c1842210xvk = new C1842210xvk(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0}), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 270, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 0, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0}), false, null, 144);
        } else {
            float f = 16;
            float f2 = 4;
            c1842210xvk = new C1842210xvk(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))}), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 144, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 0, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0}), null, true, C0MRG.LIZ(this.params, this.context, R.drawable.im_picker_search_content_bg_default), 32);
        }
        this.styleConfig = c1842210xvk;
        C1843580xxx c1843580xxx2 = this.searchRender;
        if (c1843580xxx2 != null && c1843580xxx2.LJIIJ && (editText = this.searchEt) != null) {
            TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0xy3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EditText editText2 = this.a.searchEt;
                    if (editText2 != null) {
                        editText2.requestFocus();
                    }
                    EditText editText3 = this.a.searchEt;
                    if (editText3 != null) {
                        C1749930vWu.LJI(0, editText3);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchBarApi
    public void setSearchBarShow(boolean z) {
        int i;
        View myView = getMyView();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        myView.setVisibility(i);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.search.PickerSearchEditUI$observeItemSelectHead$2", f = "PickerSearchEditUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.rips.search.PickerSearchEditUI$observeItemSelectHead$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<AbstractC1123630fEk, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PickerSearchEditUI.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AbstractC1123630fEk abstractC1123630fEk, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(abstractC1123630fEk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PickerSearchEditUI.this.reset();
                PickerSearchEditUI.this.clearText();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void playAnimatorKeyboard(boolean z) {
        ValueAnimator valueAnimatorCancelAnimation = cancelAnimation(z);
        ValueAnimator valueAnimatorPanelAnimator = panelAnimator(z);
        if (valueAnimatorCancelAnimation == null) {
            if (valueAnimatorPanelAnimator == null) {
                return;
            }
        } else if (valueAnimatorPanelAnimator != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorCancelAnimation, valueAnimatorPanelAnimator);
            animatorSet.start();
            return;
        } else {
            valueAnimatorCancelAnimation.start();
            if (valueAnimatorPanelAnimator == null) {
                return;
            }
        }
        valueAnimatorPanelAnimator.start();
    }

    private final ValueAnimator cancelAnimation(final boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        FrameLayout frameLayout;
        Context context = null;
        if (!canShowCancel()) {
            return null;
        }
        if (C174700f0.LIZ && z && (frameLayout = this.cancelAction) != null && frameLayout.getVisibility() == 0) {
            return null;
        }
        FrameLayout frameLayout2 = this.cancelAction;
        if (frameLayout2 != null) {
            context = frameLayout2.getContext();
        }
        float fDip2Px = UIUtils.dip2Px(context, 46.0f);
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        }
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS1S0100001_2(this, fDip2Px, 2));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.04lU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                animation.cancel();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                FrameLayout frameLayout3 = this.a.cancelAction;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                int i;
                Intrinsics.checkNotNullParameter(animation, "animation");
                FrameLayout frameLayout3 = this.a.cancelAction;
                if (frameLayout3 != null) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    frameLayout3.setVisibility(i);
                }
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        return valueAnimatorOfFloat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerSearchEditUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.params = (C1841180xu5) getInjectionAware().get(C1841180xu5.class, null);
        this.context = (Context) getInjectionAware().get(Context.class, null);
        this.searchRender = ((C1841180xu5) getInjectionAware().get(C1841180xu5.class, null)).LJI;
        this.searchLogic$delegate = getInjectionAware().LJIIIZ(this, PickerSearchLogicApi.class, null);
        this.stateLogic$delegate = getInjectionAware().LJIIIZ(this, PickerCellStateServiceLogic.class, null);
        this.pageLogic$delegate = getInjectionAware().LJIIIZ(this, PickerPageServiceLogic.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.headMaxWidthDefault = UIUtils.getScreenWidth((Context) getInjectionAware().get(Context.class, null)) - ((int) UIUtils.dip2Px((Context) getInjectionAware().get(Context.class, null), 95.0f));
        this.searchDelay = 500L;
        this.searchRunnable = new Runnable() { // from class: X.0MR4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                Editable text;
                PickerSearchLogicApi searchLogic = this.a.getSearchLogic();
                EditText editText = this.a.searchEt;
                if (editText != null && (text = editText.getText()) != null) {
                    string = text.toString();
                } else {
                    string = null;
                }
                searchLogic.afterTextChanged(string);
            }
        };
        this.rootUIApi$delegate = getInjectionAware().LJIIIZ(this, PickerRootUIApi.class, null);
        this.bottomApi$delegate = getInjectionAware().LJIIIZ(this, BottomUIApi.class, null);
    }

    private final ValueAnimator panelAnimator(final boolean z) {
        C1841530xue c1841530xue;
        C1841530xue c1841530xue2;
        final Integer numValueOf;
        ValueAnimator valueAnimatorOfFloat;
        long j;
        C1841530xue c1841530xue3;
        C1841530xue c1841530xue4;
        C1841180xu5 c1841180xu5 = (C1841180xu5) getInjectionAware().get(C1841180xu5.class, null);
        C1843580xxx c1843580xxx = this.searchRender;
        if (c1843580xxx != null) {
            c1841530xue = c1843580xxx.LJIIIIZZ;
        } else {
            c1841530xue = null;
        }
        boolean z2 = true;
        if (c1841530xue != null && c1841180xu5.LIZJ.LIZLLL != null) {
            final int iInitHeight = getPanelApi().initHeight();
            C1843580xxx c1843580xxx2 = this.searchRender;
            if (c1843580xxx2 != null && (c1841530xue4 = c1843580xxx2.LJIIIIZZ) != null) {
                numValueOf = Integer.valueOf(c1841530xue4.LIZ);
            } else {
                numValueOf = null;
            }
            if (iInitHeight > 0 && numValueOf != null && numValueOf.intValue() > 0) {
                if (z) {
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(iInitHeight, numValueOf.intValue());
                } else {
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(numValueOf.intValue(), iInitHeight);
                }
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xxz
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PanelApi panelApi = this.a.getPanelApi();
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        int iFloatValue = (int) ((Float) animatedValue).floatValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("panelAnimator isShow = ");
                        sb.append(z);
                        panelApi.changeDialogHeight(iFloatValue, StringBuilderCache.release(sb));
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0xy0
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        animation.cancel();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        int iIntValue;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        PanelApi panelApi = this.a.getPanelApi();
                        if (z) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = iInitHeight;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAnimationEnd isShow = ");
                        sb.append(z);
                        panelApi.changeDialogHeight(iIntValue, StringBuilderCache.release(sb));
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        int iIntValue;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        PanelApi panelApi = this.a.getPanelApi();
                        if (z) {
                            iIntValue = iInitHeight;
                        } else {
                            iIntValue = numValueOf.intValue();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAnimationStart isShow = ");
                        sb.append(z);
                        panelApi.changeDialogHeight(iIntValue, StringBuilderCache.release(sb));
                    }
                });
                C1843580xxx c1843580xxx3 = this.searchRender;
                if (c1843580xxx3 != null && (c1841530xue3 = c1843580xxx3.LJIIIIZZ) != null) {
                    j = c1841530xue3.LIZIZ;
                } else {
                    j = 300;
                }
                valueAnimatorOfFloat.setDuration(j);
                return valueAnimatorOfFloat;
            }
            IMModuleTag iMModuleTag = IMModuleTag.PICKER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("panelAnimator initHeight = ");
            sb.append(iInitHeight);
            sb.append(" focusHeight = ");
            sb.append(numValueOf);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return null;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.PICKER;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("panelAnimator isFullScene = ");
        if (c1841180xu5.LIZJ.LIZLLL != null) {
            z2 = false;
        }
        sb2.append(z2);
        sb2.append(" animationRender = ");
        C1843580xxx c1843580xxx4 = this.searchRender;
        if (c1843580xxx4 != null) {
            c1841530xue2 = c1843580xxx4.LJIIIIZZ;
        } else {
            c1841530xue2 = null;
        }
        sb2.append(c1841530xue2);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.searchRoot = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.xfy);
        this.searchContent = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.w6e);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.kkm);
        this.headRecyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        this.searchIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ka__res_0x7f0a4648);
        this.searchEt = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.w8m);
        this.clearBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.dtd);
        this.cancelAction = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.c1r);
        this.endLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.hp9);
        this.cancelActionTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.c1s);
        this.bottomLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.bxh);
        initSearchStyle();
        initSearchBG();
        initHeadListView();
        initSearchIcon();
        initSearchEdit();
        initBottomLineView();
        initClearBtn();
        initCancelAction();
        observeItemSelectHead();
        initKeyboardHelper();
    }
}
