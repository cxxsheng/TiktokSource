package com.ss.android.ugc.aweme.cmtmanager.qpresenter;

import X.AbstractC1049180dIf;
import X.C05CO;
import X.C085A;
import X.C0URI;
import X.C1043270d98;
import X.C1043750d9u;
import X.C1046170dDo;
import X.C1046950dF4;
import X.C1046960dF5;
import X.C1047900dGb;
import X.C1047910dGc;
import X.C1048860dI9;
import X.C1052180dNV;
import X.C1385605Nr;
import X.C1CUO;
import X.C619790OCo;
import X.InterfaceC1046940dF3;
import X.ViewOnFocusChangeListenerC1048880dIB;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.widget.GridSpacingItemDecoration;
import com.ss.android.ugc.aweme.cmtmanager.adapter.CmtManagerFilterItemAdapter;
import com.ss.android.ugc.aweme.cmtmanager.adapter.CommentManagerSortEnum;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.cmtmanager.qpresenter.CmtSearchAndSelectPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentManageSearchTextDisplaySettings;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListStatus;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CmtSearchAndSelectPresenter extends AbstractC1049180dIf implements InterfaceC1046940dF3 {
    public DuxTabLayout i;
    public View j;
    public DuxSearchBar l;

    /* renamed from: m, reason: collision with root package name */
    public AppCompatEditText f8939m;
    public ImageView o;
    public C619790OCo p;
    public ViewOnFocusChangeListenerC1048880dIB q;
    public C1385605Nr r;
    public DuxTabLayout.Tab s;
    public C1046960dF5 u;
    public View v;
    public boolean w;
    public C1047910dGc x;
    public List<C1048860dI9> k = new ArrayList();
    public String n = "";

    /* renamed from: t, reason: collision with root package name */
    public final Map<Integer, C1046960dF5> f8940t = new LinkedHashMap();
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 203));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 193));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 204));

    @Override // X.InterfaceC1046940dF3
    public final void LIZIZ() {
        LJJJIL();
    }

    public final CmtModel LJJIJIL() {
        return (CmtModel) this.y.getValue();
    }

    public final FrameLayout LJJIJL() {
        return (FrameLayout) this.z.getValue();
    }

    public final void LJJIL() {
        FrameLayout frameLayoutLJJIJL;
        if (LJJIJL() != null && (frameLayoutLJJIJL = LJJIJL()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLJJIJL, this.v);
        }
        LJJIJLIJ();
    }

    public final void LJJIJLIJ() {
        InputMethodManager inputMethodManager;
        Object systemService = getQContext().context().getSystemService("input_method");
        IBinder windowToken = null;
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            AppCompatEditText appCompatEditText = this.f8939m;
            if (appCompatEditText != null) {
                windowToken = appCompatEditText.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    public final void LJJJIL() {
        Integer numValueOf;
        for (C1048860dI9 c1048860dI9 : this.k) {
            DuxTabLayout.Tab tab = this.s;
            if (tab != null) {
                Integer numValueOf2 = Integer.valueOf(tab.getPosition());
                DuxTabLayout.Tab tab2 = this.s;
                if (tab2 != null) {
                    numValueOf = Integer.valueOf(tab2.getPosition());
                } else {
                    numValueOf = null;
                }
                if (Intrinsics.areEqual(numValueOf2, numValueOf)) {
                }
            }
            if (c1048860dI9.LIZLLL) {
                DuxImageView duxImageView = c1048860dI9.LIZJ;
                if (duxImageView != null) {
                    duxImageView.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082f69, R.color.__res_0x7f0600fd, getQContext().context()));
                }
            } else {
                DuxImageView duxImageView2 = c1048860dI9.LIZJ;
                if (duxImageView2 != null) {
                    duxImageView2.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082f69, R.color.TextPrimary, getQContext().context()));
                }
            }
        }
    }

    public final void LJJJJ() {
        CommentListStatus commentListStatus;
        Integer numValueOf;
        C1046170dDo c1046170dDo;
        C1043750d9u c1043750d9u;
        MutableLiveData<C1043270d98> mutableLiveData;
        C1043270d98 value;
        for (C1048860dI9 c1048860dI9 : this.k) {
            CmtModel cmtModelLJJIJIL = LJJIJIL();
            Integer numValueOf2 = null;
            if (cmtModelLJJIJIL != null && (c1046170dDo = cmtModelLJJIJIL.a) != null && (c1043750d9u = c1046170dDo.LIZ) != null && (mutableLiveData = c1043750d9u.d) != null && (value = mutableLiveData.getValue()) != null) {
                commentListStatus = value.LIZ;
            } else {
                commentListStatus = null;
            }
            if (commentListStatus != CommentListStatus.LOADING) {
                DuxTabLayout.Tab tab = c1048860dI9.LIZ;
                if (tab != null) {
                    numValueOf = Integer.valueOf(tab.getPosition());
                } else {
                    numValueOf = null;
                }
                DuxTabLayout.Tab tab2 = this.s;
                if (tab2 != null) {
                    numValueOf2 = Integer.valueOf(tab2.getPosition());
                }
                if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                    if (c1048860dI9.LIZLLL) {
                        DuxImageView duxImageView = c1048860dI9.LIZJ;
                        if (duxImageView != null) {
                            duxImageView.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082f6b, R.color.__res_0x7f0600fd, getQContext().context()));
                        }
                    } else {
                        DuxImageView duxImageView2 = c1048860dI9.LIZJ;
                        if (duxImageView2 != null) {
                            duxImageView2.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082f6b, R.color.TextPrimary, getQContext().context()));
                        }
                    }
                }
            }
        }
    }

    public final void LJJJI(C1048860dI9 c1048860dI9) {
        DuxTextView duxTextView = c1048860dI9.LIZIZ;
        if (duxTextView != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.TextPrimary));
        }
        DuxImageView duxImageView = c1048860dI9.LIZJ;
        if (duxImageView != null) {
            duxImageView.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082f69, R.color.TextPrimary, getQContext().context()));
        }
        c1048860dI9.LIZLLL = false;
    }

    public final void LJJIZ(DuxSearchBar duxSearchBar) {
        CommentListStatus commentListStatus;
        Editable text;
        C1046170dDo c1046170dDo;
        C1043750d9u c1043750d9u;
        MutableLiveData<String> mutableLiveData;
        C1046170dDo c1046170dDo2;
        C1043750d9u c1043750d9u2;
        MutableLiveData<CommentRoot<?>> mutableLiveData2;
        CommentRoot<?> value;
        C1046170dDo c1046170dDo3;
        C1043750d9u c1043750d9u3;
        MutableLiveData<C1043270d98> mutableLiveData3;
        C1043270d98 value2;
        CmtModel cmtModelLJJIJIL = LJJIJIL();
        String str = null;
        if (cmtModelLJJIJIL != null && (c1046170dDo3 = cmtModelLJJIJIL.a) != null && (c1043750d9u3 = c1046170dDo3.LIZ) != null && (mutableLiveData3 = c1043750d9u3.d) != null && (value2 = mutableLiveData3.getValue()) != null) {
            commentListStatus = value2.LIZ;
        } else {
            commentListStatus = null;
        }
        if (commentListStatus == CommentListStatus.LOADING) {
            return;
        }
        AppCompatEditText appCompatEditText = this.f8939m;
        if (appCompatEditText != null) {
            text = appCompatEditText.getText();
        } else {
            text = null;
        }
        if (StringsKt__StringsKt.isBlank(String.valueOf(text))) {
            DuxToast.showText(getQContext().context(), R.string.__res_0x7f110a63);
            if (duxSearchBar != null) {
                duxSearchBar.clearFocus();
            }
            LJJIL();
            return;
        }
        CmtModel cmtModelLJJIJIL2 = LJJIJIL();
        if (cmtModelLJJIJIL2 != null) {
            cmtModelLJJIJIL2.f8937m = this.n;
        }
        CmtModel cmtModelLJJIJIL3 = LJJIJIL();
        if (cmtModelLJJIJIL3 != null && (c1046170dDo = cmtModelLJJIJIL3.a) != null && (c1043750d9u = c1046170dDo.LIZ) != null && (mutableLiveData = c1043750d9u.c) != null) {
            CmtModel cmtModelLJJIJIL4 = LJJIJIL();
            if (cmtModelLJJIJIL4 != null && (c1046170dDo2 = cmtModelLJJIJIL4.a) != null && (c1043750d9u2 = c1046170dDo2.LIZ) != null && (mutableLiveData2 = c1043750d9u2.a) != null && (value = mutableLiveData2.getValue()) != null) {
                str = value.LIZ;
            }
            mutableLiveData.setValue(str);
        }
        if (duxSearchBar != null) {
            duxSearchBar.clearFocus();
        }
        LJJIL();
    }

    public final void LJJJ(C1046960dF5 c1046960dF5) {
        ViewGroup.LayoutParams layoutParams;
        RecyclerView recyclerView;
        int size;
        List<C1046950dF4> listLIZIZ;
        if (this.p == null) {
            this.p = new C619790OCo(getQContext().context(), this);
        }
        C619790OCo c619790OCo = this.p;
        if (c619790OCo != null) {
            if (c1046960dF5 != null && (listLIZIZ = c1046960dF5.LIZIZ()) != null) {
                size = listLIZIZ.size();
            } else {
                size = 0;
            }
            c619790OCo.LJII = size;
        }
        final C619790OCo c619790OCo2 = this.p;
        if (c619790OCo2 != null) {
            CmtManagerFilterItemAdapter cmtManagerFilterItemAdapter = c619790OCo2.LJFF;
            if (cmtManagerFilterItemAdapter != null && c1046960dF5 != null) {
                cmtManagerFilterItemAdapter.b = c1046960dF5;
                cmtManagerFilterItemAdapter.notifyDataSetChanged();
            }
            final RecyclerView recyclerView2 = c619790OCo2.LIZLLL;
            if (recyclerView2 != null) {
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0OCp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int height;
                        ViewGroup.LayoutParams layoutParams2 = recyclerView2.getLayoutParams();
                        RecyclerView recyclerView3 = c619790OCo2.LIZLLL;
                        if (recyclerView3 != null) {
                            height = recyclerView3.getHeight();
                        } else {
                            height = 0;
                        }
                        layoutParams2.height = height;
                        RecyclerView recyclerView4 = c619790OCo2.LIZLLL;
                        if (recyclerView4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView4, layoutParams2);
                        }
                    }
                });
            }
        }
        int[] iArr = new int[2];
        View view = (View) this.A.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        C619790OCo c619790OCo3 = this.p;
        if (c619790OCo3 != null) {
            View view2 = (View) this.A.getValue();
            float fLIZIZ = iArr[1] + C085A.LIZIZ(1);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(c619790OCo3.LIZ, c619790OCo3.LJII);
            RecyclerView recyclerView3 = c619790OCo3.LIZLLL;
            if (recyclerView3 != null) {
                recyclerView3.setLayoutManager(gridLayoutManager);
            }
            GridSpacingItemDecoration gridSpacingItemDecoration = c619790OCo3.LJ;
            if (gridSpacingItemDecoration != null && (recyclerView = c619790OCo3.LIZLLL) != null) {
                recyclerView.removeItemDecoration(gridSpacingItemDecoration);
            }
            GridSpacingItemDecoration gridSpacingItemDecoration2 = new GridSpacingItemDecoration(c619790OCo3.LJII, (int) UIUtils.dip2Px(c619790OCo3.LIZ, 8.0f), false);
            c619790OCo3.LJ = gridSpacingItemDecoration2;
            RecyclerView recyclerView4 = c619790OCo3.LIZLLL;
            if (recyclerView4 != null) {
                recyclerView4.addItemDecoration(gridSpacingItemDecoration2);
            }
            c619790OCo3.setClippingEnabled(false);
            RecyclerView recyclerView5 = c619790OCo3.LIZLLL;
            if (recyclerView5 != null) {
                recyclerView5.setVisibility(4);
            }
            c619790OCo3.setHeight((int) (ScreenUtils.getScreenHeight(c619790OCo3.LIZ) - fLIZIZ));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c619790OCo3, view2, 80, 0, 0);
            RecyclerView recyclerView6 = c619790OCo3.LIZLLL;
            if (recyclerView6 != null && (layoutParams = recyclerView6.getLayoutParams()) != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            RecyclerView recyclerView7 = c619790OCo3.LIZLLL;
            if (recyclerView7 != null) {
                recyclerView7.requestLayout();
            }
            RecyclerView recyclerView8 = c619790OCo3.LIZLLL;
            if (recyclerView8 != null) {
                recyclerView8.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC1046940dF3
    public final void LJIIIIZZ(C1046950dF4 c1046950dF4) {
        CommentListStatus commentListStatus;
        DuxTabLayout.Tab tab;
        C1046170dDo c1046170dDo;
        C1043750d9u c1043750d9u;
        MutableLiveData<String> mutableLiveData;
        String str;
        C1046170dDo c1046170dDo2;
        C1043750d9u c1043750d9u2;
        MutableLiveData<CommentRoot<?>> mutableLiveData2;
        CommentRoot<?> value;
        Map<String, C1046950dF4> map;
        Map<String, String> map2;
        Map<String, C1046950dF4> map3;
        CmtModel cmtModelLJJIJIL;
        CmtModel cmtModelLJJIJIL2;
        CmtModel cmtModelLJJIJIL3;
        CmtModel cmtModelLJJIJIL4;
        C1046170dDo c1046170dDo3;
        C1043750d9u c1043750d9u3;
        MutableLiveData<C1043270d98> mutableLiveData3;
        C1043270d98 value2;
        Iterator it = ((ArrayList) this.k).iterator();
        while (it.hasNext()) {
            C1048860dI9 c1048860dI9 = (C1048860dI9) it.next();
            CmtModel cmtModelLJJIJIL5 = LJJIJIL();
            if (cmtModelLJJIJIL5 != null && (c1046170dDo3 = cmtModelLJJIJIL5.a) != null && (c1043750d9u3 = c1046170dDo3.LIZ) != null && (mutableLiveData3 = c1043750d9u3.d) != null && (value2 = mutableLiveData3.getValue()) != null) {
                commentListStatus = value2.LIZ;
            } else {
                commentListStatus = null;
            }
            if (commentListStatus != CommentListStatus.LOADING && ((tab = c1048860dI9.LIZ) == null || tab.isSelected())) {
                if (StringUtilsKt.isNonNullOrEmpty(c1046950dF4.LJ)) {
                    if (Intrinsics.areEqual(c1046950dF4.LJ, "sort")) {
                        String strLIZIZ = c1046950dF4.LIZIZ();
                        if (strLIZIZ != null) {
                            switch (strLIZIZ.hashCode()) {
                                case -1259490430:
                                    if (strLIZIZ.equals("opinion") && (cmtModelLJJIJIL4 = LJJIJIL()) != null) {
                                        cmtModelLJJIJIL4.l = Integer.valueOf(CommentManagerSortEnum.OPINIONDesc.getValue());
                                        break;
                                    }
                                    break;
                                case -1109880953:
                                    if (strLIZIZ.equals("latest") && (cmtModelLJJIJIL3 = LJJIJIL()) != null) {
                                        cmtModelLJJIJIL3.l = Integer.valueOf(CommentManagerSortEnum.CreateTimeDesc.getValue());
                                        break;
                                    }
                                    break;
                                case -809579181:
                                    if (strLIZIZ.equals("earliest") && (cmtModelLJJIJIL2 = LJJIJIL()) != null) {
                                        cmtModelLJJIJIL2.l = Integer.valueOf(CommentManagerSortEnum.CreateTimeAsc.getValue());
                                        break;
                                    }
                                    break;
                                case 3321751:
                                    if (strLIZIZ.equals("like") && (cmtModelLJJIJIL = LJJIJIL()) != null) {
                                        cmtModelLJJIJIL.l = Integer.valueOf(CommentManagerSortEnum.DiggDesc.getValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    } else {
                        if (!Intrinsics.areEqual(c1046950dF4.LIZIZ(), "all_comment") && !Intrinsics.areEqual(c1046950dF4.LIZIZ(), "all_relation")) {
                            CmtModel cmtModelLJJIJIL6 = LJJIJIL();
                            if (cmtModelLJJIJIL6 != null && (map3 = cmtModelLJJIJIL6.j) != null) {
                                map3.put(c1046950dF4.LJ, c1046950dF4);
                            }
                        } else {
                            CmtModel cmtModelLJJIJIL7 = LJJIJIL();
                            if (cmtModelLJJIJIL7 != null && (map = cmtModelLJJIJIL7.j) != null) {
                                map.put(c1046950dF4.LJ, null);
                            }
                        }
                        CmtModel cmtModelLJJIJIL8 = LJJIJIL();
                        if (cmtModelLJJIJIL8 != null && (map2 = cmtModelLJJIJIL8.k) != null) {
                            map2.put(c1046950dF4.LJ, c1046950dF4.LIZIZ());
                        }
                    }
                }
                CmtModel cmtModelLJJIJIL9 = LJJIJIL();
                if (cmtModelLJJIJIL9 != null && (c1046170dDo = cmtModelLJJIJIL9.a) != null && (c1043750d9u = c1046170dDo.LIZ) != null && (mutableLiveData = c1043750d9u.c) != null) {
                    CmtModel cmtModelLJJIJIL10 = LJJIJIL();
                    if (cmtModelLJJIJIL10 != null && (c1046170dDo2 = cmtModelLJJIJIL10.a) != null && (c1043750d9u2 = c1046170dDo2.LIZ) != null && (mutableLiveData2 = c1043750d9u2.a) != null && (value = mutableLiveData2.getValue()) != null) {
                        str = value.LIZ;
                    } else {
                        str = null;
                    }
                    mutableLiveData.setValue(str);
                }
                if (Intrinsics.areEqual(c1046950dF4.LIZIZ(), "all_comment")) {
                    DuxTextView duxTextView = c1048860dI9.LIZIZ;
                    if (duxTextView != null) {
                        duxTextView.setText(R.string.__res_0x7f110a6b);
                    }
                    LJJJI(c1048860dI9);
                } else if (Intrinsics.areEqual(c1046950dF4.LIZIZ(), "all_relation")) {
                    DuxTextView duxTextView2 = c1048860dI9.LIZIZ;
                    if (duxTextView2 != null) {
                        duxTextView2.setText(R.string.__res_0x7f110a6c);
                    }
                    LJJJI(c1048860dI9);
                } else if (Intrinsics.areEqual(c1046950dF4.LIZIZ(), "latest") && !this.w) {
                    DuxTextView duxTextView3 = c1048860dI9.LIZIZ;
                    if (duxTextView3 != null) {
                        duxTextView3.setText(R.string.__res_0x7f110a15);
                    }
                    LJJJI(c1048860dI9);
                } else if (Intrinsics.areEqual(c1046950dF4.LIZIZ(), "opinion") && this.w) {
                    DuxTextView duxTextView4 = c1048860dI9.LIZIZ;
                    if (duxTextView4 != null) {
                        duxTextView4.setText(R.string.__res_0x7f110a16);
                    }
                    LJJJI(c1048860dI9);
                } else {
                    DuxTextView duxTextView5 = c1048860dI9.LIZIZ;
                    if (duxTextView5 != null) {
                        duxTextView5.setText(c1046950dF4.LIZ());
                    }
                    DuxTextView duxTextView6 = c1048860dI9.LIZIZ;
                    if (duxTextView6 != null) {
                        duxTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f0600fd));
                    }
                    DuxImageView duxImageView = c1048860dI9.LIZJ;
                    if (duxImageView != null) {
                        duxImageView.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082f69, R.color.__res_0x7f0600fd, getQContext().context()));
                    }
                    c1048860dI9.LIZLLL = true;
                }
                this.s = null;
            }
        }
        C619790OCo c619790OCo = this.p;
        if (c619790OCo != null) {
            c619790OCo.LJI = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c619790OCo);
        }
    }

    @Override // X.AbstractC1049180dIf
    public final void LJJIJ(LifecycleOwner lifecycleOwner, CmtModel modelSnapshot) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(modelSnapshot, "modelSnapshot");
        C1046170dDo c1046170dDo = modelSnapshot.a;
        if (c1046170dDo != null && (mutableLiveData = c1046170dDo.LIZIZ) != null) {
            mutableLiveData.observe(lifecycleOwner, new C05CO(new ALambdaS886S0100000_2(this, 183)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.05Nr] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0dIB] */
    @Override // X.AbstractC1049180dIf
    public final void LJJIJIIJIL(CmtModel model, View view) {
        AppCompatEditText editText;
        DuxLineInputView duxInputView;
        DuxLineInputView duxInputView2;
        Map<String, String> map;
        Map<String, String> map2;
        C1046960dF5[] c1046960dF5ArrLIZ;
        C1046960dF5 c1046960dF5;
        List<C1046950dF4> listLIZIZ;
        CmtModel cmtModelLJJIJIL;
        C1046960dF5[] c1046960dF5ArrLIZ2;
        C1046960dF5 c1046960dF52;
        List<C1046950dF4> listLIZIZ2;
        C1046960dF5[] c1046960dF5ArrLIZ3;
        C1046960dF5 c1046960dF53;
        List<C1046950dF4> listLIZIZ3;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "view");
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.f_s_res_0x7f0a2ccf);
        this.w = Intrinsics.areEqual(C1052180dNV.LJFF, "comment_summary");
        FrameLayout frameLayoutLJJIJL = LJJIJL();
        if (frameLayoutLJJIJL != null) {
            frameLayoutLJJIJL.setFocusable(true);
        }
        FrameLayout frameLayoutLJJIJL2 = LJJIJL();
        if (frameLayoutLJJIJL2 != null) {
            frameLayoutLJJIJL2.setFocusableInTouchMode(true);
        }
        DuxTabLayout duxTabLayout = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zww);
        this.i = duxTabLayout;
        if (duxTabLayout != null) {
            duxTabLayout.setVisibility(0);
        }
        this.x = new C1047900dGb().LIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1048860dI9(getQContext().context(), new C0URI(R.string.__res_0x7f110a6b, 0), this.i));
        arrayList.add(new C1048860dI9(getQContext().context(), new C0URI(R.string.__res_0x7f110a6c, 1), this.i));
        if (this.w) {
            arrayList.add(new C1048860dI9(getQContext().context(), new C0URI(R.string.__res_0x7f110a16, 2), this.i));
        } else {
            arrayList.add(new C1048860dI9(getQContext().context(), new C0URI(R.string.__res_0x7f110a15, 2), this.i));
        }
        this.k = arrayList;
        if (this.w) {
            C1047910dGc c1047910dGc = this.x;
            if (c1047910dGc != null && (c1046960dF5ArrLIZ3 = c1047910dGc.LIZ()) != null && (c1046960dF53 = (C1046960dF5) ArraysKt___ArraysKt.getOrNull(c1046960dF5ArrLIZ3, 2)) != null && (listLIZIZ3 = c1046960dF53.LIZIZ()) != null) {
                listLIZIZ3.set(0, new C1046950dF4(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110a15), "latest", false, 0, "", ""));
            }
            C1047910dGc c1047910dGc2 = this.x;
            if (c1047910dGc2 != null && (c1046960dF5ArrLIZ2 = c1047910dGc2.LIZ()) != null && (c1046960dF52 = (C1046960dF5) ArraysKt___ArraysKt.getOrNull(c1046960dF5ArrLIZ2, 2)) != null && (listLIZIZ2 = c1046960dF52.LIZIZ()) != null) {
                listLIZIZ2.add(0, new C1046950dF4(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110a16), "opinion", true, 3, "", ""));
            }
        }
        C1047910dGc c1047910dGc3 = this.x;
        if (c1047910dGc3 != null && (c1046960dF5ArrLIZ = c1047910dGc3.LIZ()) != null && (c1046960dF5 = (C1046960dF5) ArraysKt___ArraysKt.getOrNull(c1046960dF5ArrLIZ, 2)) != null && (listLIZIZ = c1046960dF5.LIZIZ()) != null) {
            for (C1046950dF4 c1046950dF4 : listLIZIZ) {
                if (c1046950dF4.LIZJ && (cmtModelLJJIJIL = LJJIJIL()) != null) {
                    cmtModelLJJIJIL.l = Integer.valueOf(c1046950dF4.LIZLLL);
                }
            }
        }
        DuxTabLayout duxTabLayout2 = this.i;
        if (duxTabLayout2 != null) {
            duxTabLayout2.LIZIZ(new C1CUO() { // from class: X.0dIC
                @Override // X.C1CUO
                public final void LIZ(DuxTabLayout.Tab tab) {
                    if (Intrinsics.areEqual(tab, this.LIZ.s)) {
                        C619790OCo c619790OCo = this.LIZ.p;
                        if (c619790OCo != null) {
                            c619790OCo.LJI = false;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c619790OCo);
                        }
                        this.LIZ.LJJJIL();
                    }
                }

                @Override // X.C1CUO
                public final void LIZIZ(DuxTabLayout.Tab tab) {
                    if (Intrinsics.areEqual(this.LIZ.s, tab)) {
                        C619790OCo c619790OCo = this.LIZ.p;
                        if (c619790OCo != null) {
                            c619790OCo.LJI = true;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c619790OCo);
                        }
                        CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter = this.LIZ;
                        cmtSearchAndSelectPresenter.s = null;
                        cmtSearchAndSelectPresenter.LJJJIL();
                        C619790OCo c619790OCo2 = this.LIZ.p;
                        if (c619790OCo2 != null) {
                            c619790OCo2.LJI = false;
                            return;
                        }
                        return;
                    }
                    CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter2 = this.LIZ;
                    if (cmtSearchAndSelectPresenter2.s != null) {
                        return;
                    }
                    cmtSearchAndSelectPresenter2.LJJJ(cmtSearchAndSelectPresenter2.u);
                    CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter3 = this.LIZ;
                    cmtSearchAndSelectPresenter3.s = tab;
                    cmtSearchAndSelectPresenter3.LJJJJ();
                }

                @Override // X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab) {
                    int length;
                    C1046960dF5 c1046960dF54;
                    C1046960dF5[] c1046960dF5ArrLIZ4;
                    C1046960dF5[] c1046960dF5ArrLIZ5;
                    if (tab != null) {
                        CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter = this.LIZ;
                        if (tab.getPosition() >= 0) {
                            int position = tab.getPosition();
                            C1047910dGc c1047910dGc4 = cmtSearchAndSelectPresenter.x;
                            if (c1047910dGc4 != null && (c1046960dF5ArrLIZ5 = c1047910dGc4.LIZ()) != null) {
                                length = c1046960dF5ArrLIZ5.length;
                            } else {
                                length = 0;
                            }
                            if (position < length) {
                                int position2 = tab.getPosition();
                                if (!cmtSearchAndSelectPresenter.f8940t.containsKey(Integer.valueOf(position2))) {
                                    Map<Integer, C1046960dF5> map3 = cmtSearchAndSelectPresenter.f8940t;
                                    Integer numValueOf = Integer.valueOf(position2);
                                    C1047910dGc c1047910dGc5 = cmtSearchAndSelectPresenter.x;
                                    if (c1047910dGc5 != null && (c1046960dF5ArrLIZ4 = c1047910dGc5.LIZ()) != null) {
                                        c1046960dF54 = c1046960dF5ArrLIZ4[position2];
                                    } else {
                                        c1046960dF54 = null;
                                    }
                                    map3.put(numValueOf, c1046960dF54);
                                }
                                cmtSearchAndSelectPresenter.u = (C1046960dF5) ((LinkedHashMap) cmtSearchAndSelectPresenter.f8940t).get(Integer.valueOf(position2));
                            }
                        }
                    }
                    CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter2 = this.LIZ;
                    cmtSearchAndSelectPresenter2.LJJJ(cmtSearchAndSelectPresenter2.u);
                    CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter3 = this.LIZ;
                    cmtSearchAndSelectPresenter3.s = tab;
                    cmtSearchAndSelectPresenter3.LJJJJ();
                }
            });
        }
        CmtModel cmtModelLJJIJIL2 = LJJIJIL();
        if (cmtModelLJJIJIL2 != null && (map2 = cmtModelLJJIJIL2.k) != null) {
            map2.put(getQContext().context().getString(R.string.__res_0x7f1109e4), "all_comment");
        }
        CmtModel cmtModelLJJIJIL3 = LJJIJIL();
        if (cmtModelLJJIJIL3 != null && (map = cmtModelLJJIJIL3.k) != null) {
            map.put(getQContext().context().getString(R.string.__res_0x7f110a03), "all_relation");
        }
        DuxSearchBar duxSearchBar = (DuxSearchBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.sv9);
        this.l = duxSearchBar;
        if (duxSearchBar != null) {
            duxSearchBar.setVisibility(0);
        }
        DuxSearchBar duxSearchBar2 = this.l;
        ImageView ivClear = null;
        if (duxSearchBar2 != null && (duxInputView2 = duxSearchBar2.getDuxInputView()) != null) {
            editText = duxInputView2.getEditText();
        } else {
            editText = null;
        }
        this.f8939m = editText;
        DuxSearchBar duxSearchBar3 = this.l;
        if (duxSearchBar3 != null && (duxInputView = duxSearchBar3.getDuxInputView()) != null) {
            ivClear = duxInputView.getIvClear();
        }
        this.o = ivClear;
        DuxSearchBar duxSearchBar4 = this.l;
        if (duxSearchBar4 != null) {
            duxSearchBar4.getTvSearchAction();
        }
        this.r = new TextView.OnEditorActionListener() { // from class: X.05Nr
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                InputMethodManager inputMethodManager;
                Context context;
                if (i == 3) {
                    CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter = this.a;
                    AppCompatEditText appCompatEditText = cmtSearchAndSelectPresenter.f8939m;
                    if (appCompatEditText != null) {
                        appCompatEditText.setImeOptions(3);
                    }
                    AppCompatEditText appCompatEditText2 = cmtSearchAndSelectPresenter.f8939m;
                    Object systemService = null;
                    if (appCompatEditText2 != null && (context = appCompatEditText2.getContext()) != null) {
                        systemService = context.getSystemService("input_method");
                    }
                    if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                        inputMethodManager.restartInput(cmtSearchAndSelectPresenter.f8939m);
                    }
                    CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter2 = this.a;
                    cmtSearchAndSelectPresenter2.LJJIZ(cmtSearchAndSelectPresenter2.l);
                    return true;
                }
                return false;
            }
        };
        this.q = new View.OnFocusChangeListener() { // from class: X.0dIB
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                InputMethodManager inputMethodManager;
                FrameLayout frameLayoutLJJIJL3;
                if (z) {
                    DuxSearchBar duxSearchBar5 = this.a.l;
                    String text = null;
                    if (duxSearchBar5 != null) {
                        text = duxSearchBar5.getText();
                    }
                    if (text != null && text.length() != 0) {
                        DuxSearchBar duxSearchBar6 = this.a.l;
                        if (duxSearchBar6 != null) {
                            duxSearchBar6.a.showClear();
                        }
                        DuxSearchBar duxSearchBar7 = this.a.l;
                        if (duxSearchBar7 != null) {
                            duxSearchBar7.D1();
                        }
                    }
                    CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter = this.a;
                    if (cmtSearchAndSelectPresenter.v == null) {
                        View view3 = new View(cmtSearchAndSelectPresenter.getQContext().context());
                        cmtSearchAndSelectPresenter.v = view3;
                        view3.setBackground(ContextCompat.getDrawable(cmtSearchAndSelectPresenter.getQContext().context(), R.color.__res_0x7f060261));
                    }
                    View view4 = cmtSearchAndSelectPresenter.v;
                    if (view4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(cmtSearchAndSelectPresenter, 1597));
                    }
                    if (cmtSearchAndSelectPresenter.LJJIJL() != null && (frameLayoutLJJIJL3 = cmtSearchAndSelectPresenter.LJJIJL()) != null && frameLayoutLJJIJL3.indexOfChild(cmtSearchAndSelectPresenter.v) == -1) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams.topMargin = (int) (StatusBarUtils.getStatusBarHeight(cmtSearchAndSelectPresenter.getQContext().context()) + C085A.LIZIZ(98));
                        FrameLayout frameLayoutLJJIJL4 = cmtSearchAndSelectPresenter.LJJIJL();
                        if (frameLayoutLJJIJL4 != null) {
                            frameLayoutLJJIJL4.addView(cmtSearchAndSelectPresenter.v, layoutParams);
                        }
                    }
                    CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter2 = this.a;
                    Object systemService = cmtSearchAndSelectPresenter2.getQContext().context().getSystemService("input_method");
                    if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                        inputMethodManager.showSoftInput(cmtSearchAndSelectPresenter2.f8939m, 0);
                    }
                    C619790OCo c619790OCo = this.a.p;
                    if (c619790OCo != null) {
                        c619790OCo.LJI = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c619790OCo);
                    }
                    this.a.LJJJIL();
                }
            }
        };
        DuxSearchBar duxSearchBar5 = this.l;
        if (duxSearchBar5 != null) {
            duxSearchBar5.hideTextAction();
            ViewExtensionsKt.makeGone(duxSearchBar5.d);
            duxSearchBar5.h.LIZ = false;
            duxSearchBar5.a.showClear();
            DuxSearchBar.Config config = duxSearchBar5.getConfig();
            config.LJIILJJIL = this.q;
            config.setTextActionClickListener(new ACListenerS16S0200000_2(this, duxSearchBar5, 365));
            config.LJFF = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.TextPrimary));
            duxSearchBar5.E1(config);
            duxSearchBar5.setEditOnFocusChange(this.q);
        }
        AppCompatEditText appCompatEditText = this.f8939m;
        if (appCompatEditText != null) {
            appCompatEditText.setImeOptions(3);
            appCompatEditText.setFocusable(true);
            appCompatEditText.setFocusableInTouchMode(true);
            appCompatEditText.addTextChangedListener(new TextWatcher() { // from class: X.0dIA
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    Editable text;
                    AppCompatEditText appCompatEditText2 = this.a.f8939m;
                    if (appCompatEditText2 != null && (text = appCompatEditText2.getText()) != null && text.length() - 100 > 0) {
                        CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter = this.a;
                        String strSubstring = String.valueOf(editable).substring(0, 100);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        cmtSearchAndSelectPresenter.n = strSubstring;
                        CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter2 = this.a;
                        AppCompatEditText appCompatEditText3 = cmtSearchAndSelectPresenter2.f8939m;
                        if (appCompatEditText3 != null) {
                            appCompatEditText3.setText(cmtSearchAndSelectPresenter2.n);
                        }
                        AppCompatEditText appCompatEditText4 = this.a.f8939m;
                        if (appCompatEditText4 != null) {
                            appCompatEditText4.setSelection(100);
                        }
                        DuxToast.showText(this.a.getQContext().context(), R.string.__res_0x7f110a68);
                    }
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    CmtModel cmtModelLJJIJIL4;
                    String str;
                    AppCompatEditText appCompatEditText2;
                    Editable text;
                    if (!TextUtils.isEmpty(charSequence) && ((appCompatEditText2 = this.a.f8939m) == null || (text = appCompatEditText2.getText()) == null || text.length() - 100 <= 0)) {
                        this.a.n = String.valueOf(charSequence);
                        DuxSearchBar duxSearchBar6 = this.a.l;
                        if (duxSearchBar6 != null && duxSearchBar6.h.LIZIZ != null) {
                            ViewExtensionsKt.LJIIIIZZ(duxSearchBar6.d);
                            duxSearchBar6.h.LIZ = true;
                            duxSearchBar6.hideTextAction();
                        }
                        DuxSearchBar duxSearchBar7 = this.a.l;
                        if (duxSearchBar7 != null) {
                            duxSearchBar7.D1();
                            return;
                        }
                        return;
                    }
                    if (!((Boolean) CommentManageSearchTextDisplaySettings.LIZ.getValue()).booleanValue() && (cmtModelLJJIJIL4 = this.a.LJJIJIL()) != null && (str = cmtModelLJJIJIL4.f8937m) != null && str.length() != 0) {
                        DuxSearchBar duxSearchBar8 = this.a.l;
                        if (duxSearchBar8 == null) {
                            return;
                        }
                        duxSearchBar8.a.hideClear();
                        return;
                    }
                    DuxSearchBar duxSearchBar9 = this.a.l;
                    if (duxSearchBar9 != null) {
                        duxSearchBar9.a.hideClear();
                    }
                    DuxSearchBar duxSearchBar10 = this.a.l;
                    if (duxSearchBar10 == null) {
                        return;
                    }
                    duxSearchBar10.hideTextAction();
                }
            });
            appCompatEditText.setOnEditorActionListener(this.r);
        }
        ImageView imageView = this.o;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS61S0100000_24(this, 15));
        }
    }
}
