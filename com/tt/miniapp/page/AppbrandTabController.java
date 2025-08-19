package com.tt.miniapp.page;

import X.C0JV9;
import X.C0JVA;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.TabBar;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.page.AppbrandTabHost;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AppbrandTabController implements ITabController {
    public static final Companion Companion = new Companion();
    public final BdpAppContext mAppContext;
    public int mColor;
    public final Context mContext;
    public Bitmap mSelectDrawable;
    public int mSelectedColor;
    public String mSelectedIconPath;
    public final TabBar.TabContent mTabContent;
    public final int mTabIndex;
    public boolean mTabSelected;
    public final AppbrandTabItem mTabView;
    public String mText;
    public Bitmap mUnSelectDrawable;
    public String mUnSelectedIconPath;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.page.ITabController
    public TabBar.TabContent getTabContext() {
        return this.mTabContent;
    }

    @Override // com.tt.miniapp.page.ITabController
    public void setSelected() {
        ImageView tabImageView;
        this.mTabSelected = true;
        TextView tabTextView = this.mTabView.getTabTextView();
        if (tabTextView != null) {
            tabTextView.setTextColor(this.mSelectedColor);
        }
        if (this.mSelectDrawable != null && (tabImageView = this.mTabView.getTabImageView()) != null) {
            tabImageView.setImageBitmap(this.mSelectDrawable);
        }
    }

    @Override // com.tt.miniapp.page.ITabController
    public void setUnSelected() {
        ImageView tabImageView;
        this.mTabSelected = false;
        TextView tabTextView = this.mTabView.getTabTextView();
        if (tabTextView != null) {
            tabTextView.setTextColor(this.mColor);
        }
        if (this.mUnSelectDrawable != null && (tabImageView = this.mTabView.getTabImageView()) != null) {
            tabImageView.setImageBitmap(this.mUnSelectDrawable);
        }
    }

    private final void requestSelectDrawable(String str) {
        BdpPool.executeQuickly(new ALambdaS187S1100000_11(this, str, 30));
    }

    private final void requestUnSelectDrawable(String str) {
        BdpPool.executeQuickly(new ALambdaS187S1100000_11(this, str, 31));
    }

    private final int getTextLength(String str) {
        char[] charArray = str.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        int i = 0;
        for (char c : charArray) {
            if (c > 127) {
                i += 2;
            } else {
                i++;
            }
        }
        return i;
    }

    @Override // com.tt.miniapp.page.ITabController
    public void setColor(int i) {
        TextView tabTextView;
        this.mColor = i;
        if (!this.mTabSelected && (tabTextView = this.mTabView.getTabTextView()) != null) {
            tabTextView.setTextColor(this.mColor);
        }
    }

    @Override // com.tt.miniapp.page.ITabController
    public void setSelectedColor(int i) {
        TextView tabTextView;
        this.mSelectedColor = i;
        if (this.mTabSelected && (tabTextView = this.mTabView.getTabTextView()) != null) {
            tabTextView.setTextColor(this.mSelectedColor);
        }
    }

    private final String trimText(char[] cArr) {
        if (cArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (char c : cArr) {
            if (c > 255) {
                i += 2;
            } else {
                i++;
            }
            if (i >= 12) {
                sb.append("...");
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "trimedText.append(TabBar…XT_TRIM_LEBEL).toString()");
                return string;
            }
            sb.append(c);
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "trimedText.toString()");
        return string2;
    }

    @Override // com.tt.miniapp.page.ITabController
    public void setRedDotVisibility(boolean z) {
        if (z) {
            ImageView redDotImageView = this.mTabView.getRedDotImageView();
            if (redDotImageView != null) {
                redDotImageView.setVisibility(0);
            }
            TextView redDotNumberTextView = this.mTabView.getRedDotNumberTextView();
            if (redDotNumberTextView != null) {
                redDotNumberTextView.setVisibility(8);
            }
            ImageView redDotMoreImageView = this.mTabView.getRedDotMoreImageView();
            if (redDotMoreImageView != null) {
                redDotMoreImageView.setVisibility(8);
                return;
            }
            return;
        }
        ImageView redDotImageView2 = this.mTabView.getRedDotImageView();
        if (redDotImageView2 == null) {
            return;
        }
        redDotImageView2.setVisibility(8);
    }

    private final void showBadgeMore(boolean z) {
        if (z) {
            ImageView redDotMoreImageView = this.mTabView.getRedDotMoreImageView();
            if (redDotMoreImageView != null) {
                redDotMoreImageView.setVisibility(0);
            }
            TextView redDotNumberTextView = this.mTabView.getRedDotNumberTextView();
            if (redDotNumberTextView != null) {
                ViewGroup.LayoutParams layoutParams = redDotNumberTextView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) UIUtils.dip2Px(this.mContext, 18.0f);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(redDotNumberTextView, layoutParams);
                redDotNumberTextView.setText("");
                redDotNumberTextView.setVisibility(0);
                return;
            }
            return;
        }
        ImageView redDotMoreImageView2 = this.mTabView.getRedDotMoreImageView();
        if (redDotMoreImageView2 != null) {
            redDotMoreImageView2.setVisibility(8);
        }
        TextView redDotNumberTextView2 = this.mTabView.getRedDotNumberTextView();
        if (redDotNumberTextView2 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = redDotNumberTextView2.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = -2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(redDotNumberTextView2, layoutParams2);
        redDotNumberTextView2.setVisibility(0);
    }

    @Override // com.tt.miniapp.page.ITabController
    public void setBadge(boolean z, String text) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!z) {
            TextView redDotNumberTextView = this.mTabView.getRedDotNumberTextView();
            if (redDotNumberTextView != null) {
                redDotNumberTextView.setVisibility(8);
            }
            ImageView redDotMoreImageView = this.mTabView.getRedDotMoreImageView();
            if (redDotMoreImageView != null) {
                redDotMoreImageView.setVisibility(8);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(text)) {
            showBadgeMore(true);
            return;
        }
        setRedDotVisibility(false);
        try {
            int i = Integer.parseInt(text);
            if (i >= 0 && i < 100) {
                showBadgeMore(false);
                TextView redDotNumberTextView2 = this.mTabView.getRedDotNumberTextView();
                if (redDotNumberTextView2 == null) {
                    return;
                }
                redDotNumberTextView2.setText(text);
                return;
            }
            showBadgeMore(true);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pag.app60", "sebad", "java/lang/NumberFormatException", ProfileManager.VERSION);
            if (getTextLength(text) > 4) {
                showBadgeMore(true);
                return;
            }
            showBadgeMore(false);
            TextView redDotNumberTextView3 = this.mTabView.getRedDotNumberTextView();
            if (redDotNumberTextView3 == null) {
                return;
            }
            redDotNumberTextView3.setText(text);
        }
    }

    @Override // com.tt.miniapp.page.ITabController
    public String setItem(String text, String str, String str2) {
        boolean z;
        Intrinsics.checkNotNullParameter(text, "text");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppbrandTabController", "iconPath ", str, " unSelectPath ", str2);
        }
        if (!TextUtils.isEmpty(text)) {
            this.mText = text;
            TextView tabTextView = this.mTabView.getTabTextView();
            if (tabTextView != null) {
                tabTextView.setVisibility(0);
                char[] charArray = text.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                tabTextView.setText(trimText(charArray));
            }
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (((AbsPkgSource) this.mAppContext.getService(AbsPkgSource.class)).syncFindFileInMainPkg(str) != null) {
                this.mUnSelectedIconPath = str;
                requestUnSelectDrawable(str);
            } else {
                this.mUnSelectedIconPath = "";
                return "iconPath not found";
            }
        }
        if (this.mUnSelectedIconPath.length() != 0 && str2 != null && str2.length() != 0) {
            if (((AbsPkgSource) this.mAppContext.getService(AbsPkgSource.class)).syncFindFileInMainPkg(str2) != null) {
                this.mSelectedIconPath = str2;
                requestSelectDrawable(str2);
            } else {
                this.mSelectedIconPath = "";
                return "selectedIconPath not found";
            }
        }
        return "";
    }

    public AppbrandTabController(BdpAppContext mAppContext, AppbrandTabItem mTabView, TabBar.TabContent mTabContent, AppbrandTabHost.AppbrandTabInfo tabInfo, int i) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        Intrinsics.checkNotNullParameter(mTabView, "mTabView");
        Intrinsics.checkNotNullParameter(mTabContent, "mTabContent");
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        this.mAppContext = mAppContext;
        this.mTabView = mTabView;
        this.mTabContent = mTabContent;
        this.mTabIndex = i;
        Application applicationContext = mAppContext.getApplicationContext();
        this.mContext = applicationContext;
        this.mText = mTabContent.text;
        this.mColor = tabInfo.getColor();
        this.mSelectedColor = tabInfo.getSelectedColor();
        this.mUnSelectedIconPath = mTabContent.iconPath;
        this.mSelectedIconPath = mTabContent.selectedIconPath;
        BdpAppContextLogger log = mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<init> text=");
        sb.append(this.mText);
        log.i("AppbrandTabController", StringBuilderCache.release(sb));
        BdpCustomUiConfig customUiConfig = BdpCustomUiConfig.getCustomUiConfig();
        Intrinsics.checkNotNullExpressionValue(customUiConfig, "getCustomUiConfig()");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(customUiConfig.getBdpCustomColorConfig().getTabDotColor());
        ImageView redDotImageView = mTabView.getRedDotImageView();
        if (redDotImageView != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            gradientDrawable.setStroke(1, -1);
            redDotImageView.setBackground(gradientDrawable);
        }
        TextView redDotNumberTextView = mTabView.getRedDotNumberTextView();
        if (redDotNumberTextView != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            gradientDrawable2.setCornerRadius(UIUtils.dip2Px(applicationContext, 6.0f));
            gradientDrawable2.setStroke(1, -1);
            redDotNumberTextView.setBackground(gradientDrawable2);
        }
        final GestureDetector gestureDetector = new GestureDetector(applicationContext, new GestureDetector.SimpleOnGestureListener() { // from class: com.tt.miniapp.page.AppbrandTabController$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                IApiRuntime apiRuntime = ((CpApiService) this.this$0.mAppContext.getService(CpApiService.class)).getApiRuntime();
                JsRuntimeService jsRuntimeService = (JsRuntimeService) this.this$0.mAppContext.getService(JsRuntimeService.class);
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                C0JVA c0jva = new C0JVA();
                c0jva.LIZ.put("index", Integer.valueOf(this.this$0.mTabIndex));
                c0jva.LIZ.put("pagePath", this.this$0.mTabContent.pagePath);
                c0jva.LIZ.put("text", this.this$0.mText);
                jsRuntimeService.handleApiInvoke(companion.create(apiRuntime, "onTabbarDoubleTap", new BdpCpApiInvokeParam(c0jva.LIZ)).build());
                return super.onDoubleTap(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                IApiRuntime apiRuntime = ((CpApiService) this.this$0.mAppContext.getService(CpApiService.class)).getApiRuntime();
                JsRuntimeService jsRuntimeService = (JsRuntimeService) this.this$0.mAppContext.getService(JsRuntimeService.class);
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                C0JV9 c0jv9 = new C0JV9();
                c0jv9.LIZ.put("index", Integer.valueOf(this.this$0.mTabIndex));
                c0jv9.LIZ.put("pagePath", this.this$0.mTabContent.pagePath);
                c0jv9.LIZ.put("text", this.this$0.mText);
                jsRuntimeService.handleApiInvoke(companion.create(apiRuntime, "onTabItemTap", new BdpCpApiInvokeParam(c0jv9.LIZ)).build());
                return super.onSingleTapConfirmed(e);
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mTabView, new View.OnTouchListener() { // from class: com.tt.miniapp.page.AppbrandTabController.3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return gestureDetector.onTouchEvent(motionEvent);
            }
        });
        setItem(this.mText, this.mUnSelectedIconPath, this.mSelectedIconPath);
    }
}
