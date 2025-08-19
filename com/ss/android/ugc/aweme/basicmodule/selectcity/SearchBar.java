package com.ss.android.ugc.aweme.basicmodule.selectcity;

import X.C0X2L;
import X.C0XNL;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SearchBar;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectCityMob;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SearchBar extends LinearLayout implements View.OnClickListener {
    public DmtEditText a;
    public ImageView b;
    public DmtTextView c;
    public C0X2L d;
    public SelectCityMob e;

    public final ImageView getMClearButton() {
        return this.b;
    }

    public final DmtEditText getMEditText() {
        return this.a;
    }

    public final String getHintString() {
        CharSequence hint;
        DmtEditText dmtEditText = this.a;
        if (dmtEditText != null) {
            hint = dmtEditText.getHint();
        } else {
            hint = null;
        }
        return String.valueOf(hint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        DmtEditText dmtEditText;
        if (!super.hasFocus() && ((dmtEditText = this.a) == null || !dmtEditText.hasFocus())) {
            return false;
        }
        return true;
    }

    public final void setMClearButton(ImageView imageView) {
        this.b = imageView;
    }

    public final void setMEditText(DmtEditText dmtEditText) {
        this.a = dmtEditText;
    }

    public final void setSearchBarListener(C0X2L c0x2l) {
        this.d = c0x2l;
    }

    public final void setHintString(String str) {
        DmtEditText dmtEditText = this.a;
        if (dmtEditText != null) {
            dmtEditText.setHint(str);
        }
    }

    public final void setMob(SelectCityMob selectCityMob) {
        Intrinsics.checkNotNullParameter(selectCityMob, "selectCityMob");
        this.e = selectCityMob;
    }

    public final void setSearchBarCancelTextColor(int i) {
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(i);
        }
    }

    public final void setSearchBarPlaceholderTextColor(int i) {
        DmtEditText dmtEditText = this.a;
        if (dmtEditText != null) {
            dmtEditText.setHintTextColor(i);
        }
    }

    public final void setSearchBarTextColor(int i) {
        DmtEditText dmtEditText = this.a;
        if (dmtEditText != null) {
            dmtEditText.setTextColor(i);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, SearchBar.class.getName());
            LIZ(this, view);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sel1.SearchBar", "com_ss_android_ugc_aweme_basicmodule_selectcity_SearchBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d26ce, this);
        this.a = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.et_search_kw);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.btn_clear);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.search_btn);
        DmtEditText dmtEditText = this.a;
        if (dmtEditText != null) {
            dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.0XLo
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    boolean zEquals;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (!TextUtils.isEmpty(s.toString())) {
                        ImageView mClearButton = this.a.getMClearButton();
                        if (mClearButton != null) {
                            mClearButton.setVisibility(0);
                        }
                    } else {
                        ImageView mClearButton2 = this.a.getMClearButton();
                        if (mClearButton2 != null) {
                            mClearButton2.setVisibility(8);
                        }
                    }
                    C0X2L c0x2l = this.a.d;
                    if (c0x2l != null) {
                        C851460XLp c851460XLp = (C851460XLp) c0x2l;
                        if (TextUtils.isEmpty(s)) {
                            c851460XLp.LIZIZ.d.setVisibility(8);
                            C851480XLr<Character, List<Integer>> c851480XLr = c851460XLp.LIZIZ.l.LIZIZ;
                            ArrayList<C851480XLr<Character, List<Integer>>> arrayList = c851480XLr.LIZJ;
                            if (arrayList != null) {
                                arrayList.clear();
                            }
                            c851480XLr.LIZJ = null;
                            c851480XLr.LIZLLL = null;
                            c851460XLp.LIZIZ.f.setVisibility(8);
                            return;
                        }
                        c851460XLp.LIZIZ.d.setVisibility(0);
                        System.currentTimeMillis();
                        String string = s.toString();
                        if (c851460XLp.LIZ.length() > string.length()) {
                            zEquals = c851460XLp.LIZ.substring(0, string.length()).equals(string);
                        } else {
                            zEquals = string.substring(0, c851460XLp.LIZ.length()).equals(string);
                        }
                        if (!zEquals) {
                            int length = string.length();
                            for (int i = length - 1; i >= 0; i--) {
                                c851460XLp.LIZIZ.l.LIZ(string.substring(0, length - i));
                            }
                        }
                        c851460XLp.LIZ = string;
                        List<Integer> listLIZ = c851460XLp.LIZIZ.l.LIZ(string);
                        System.currentTimeMillis();
                        C851490XLs c851490XLs = c851460XLp.LIZIZ.n;
                        c851490XLs.a = listLIZ;
                        c851490XLs.notifyDataSetChanged();
                        if (CollectionUtils.isEmpty(listLIZ)) {
                            c851460XLp.LIZIZ.f.showEmpty();
                        } else {
                            c851460XLp.LIZIZ.f.setVisibility(8);
                        }
                        SelectCityMob selectCityMob = c851460XLp.LIZIZ.E;
                        if (selectCityMob == null) {
                            return;
                        }
                        selectCityMob.LIZ(SelectCityMob.ClickPosition.ENTER_KEYWORDS);
                    }
                }
            });
        }
        DmtEditText dmtEditText2 = this.a;
        if (dmtEditText2 != null) {
            dmtEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0X2K
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    SelectCityMob selectCityMob;
                    if (!z) {
                        SearchBar searchBar = this.a;
                        Intrinsics.checkNotNull(view);
                        searchBar.getClass();
                        InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 2);
                        }
                        DmtTextView dmtTextView = this.a.c;
                        if (dmtTextView != null) {
                            dmtTextView.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    DmtTextView dmtTextView2 = this.a.c;
                    if ((dmtTextView2 == null || dmtTextView2.getVisibility() != 0) && (selectCityMob = this.a.e) != null) {
                        selectCityMob.LIZ(SelectCityMob.ClickPosition.SEARCH_BOX);
                    }
                    DmtTextView dmtTextView3 = this.a.c;
                    if (dmtTextView3 == null) {
                        return;
                    }
                    dmtTextView3.setVisibility(0);
                }
            });
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, this);
        }
        setOrientation(0);
    }

    public static void LIZ(SearchBar searchBar, View v) {
        searchBar.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getId() == R.id.btn_clear) {
            DmtEditText dmtEditText = searchBar.a;
            if (dmtEditText != null) {
                dmtEditText.setText("");
            }
            ImageView imageView = searchBar.b;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        } else if (v.getId() == R.id.search_btn) {
            DmtEditText dmtEditText2 = searchBar.a;
            if (dmtEditText2 != null) {
                dmtEditText2.clearFocus();
            }
            DmtEditText dmtEditText3 = searchBar.a;
            if (dmtEditText3 != null) {
                dmtEditText3.setText("");
            }
            ImageView imageView2 = searchBar.b;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            SelectCityMob selectCityMob = searchBar.e;
            if (selectCityMob != null) {
                selectCityMob.LIZ(SelectCityMob.ClickPosition.SEARCH_BOX_CANCEL);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + searchBar.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sel1.SearchBar", "com_ss_android_ugc_aweme_basicmodule_selectcity_SearchBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
