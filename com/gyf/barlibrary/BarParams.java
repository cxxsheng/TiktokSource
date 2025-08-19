package com.gyf.barlibrary;

import android.view.View;
import androidx.core.view.ViewCompat;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class BarParams implements Cloneable {
    public float autoNavigationBarDarkModeAlpha;
    public boolean autoNavigationBarDarkModeEnable;
    public float autoStatusBarDarkModeAlpha;
    public boolean autoStatusBarDarkModeEnable;
    public int flymeOSStatusBarFontColor;
    public boolean fullScreen;
    public boolean hideNavigationBar;
    public float navigationBarAlpha;
    public boolean navigationBarDarkIcon;
    public OnKeyboardListener onKeyboardListener;
    public float statusBarAlpha;
    public int statusBarColor;
    public boolean statusBarDarkFont;
    public View statusBarView;
    public View titleBarView;
    public int navigationBarColor = ViewCompat.MEASURED_STATE_MASK;
    public boolean useDefaultNavigationBarColor = true;
    public int defaultNavigationBarColor = ViewCompat.MEASURED_STATE_MASK;
    public BarHide barHide = BarHide.FLAG_SHOW_BAR;
    public boolean statusBarColorEnabled = true;
    public int statusBarColorTransform = ViewCompat.MEASURED_STATE_MASK;
    public int navigationBarColorTransform = ViewCompat.MEASURED_STATE_MASK;
    public Map<View, Map<Integer, Integer>> viewMap = new HashMap();
    public float viewAlpha = 0.0f;
    public int contentColor = 0;
    public int contentColorTransform = ViewCompat.MEASURED_STATE_MASK;
    public float contentAlpha = 0.0f;
    public boolean fits = false;
    public boolean isSupportActionBar = false;
    public boolean keyboardEnable = false;
    public int keyboardMode = 18;
    public boolean navigationBarEnable = true;
    public boolean navigationBarWithKitkatEnable = true;
    public boolean navigationBarWithEMUI3Enable = true;
    public boolean fixMarginAtBottom = false;

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BarParams m690clone() {
        try {
            return (BarParams) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
