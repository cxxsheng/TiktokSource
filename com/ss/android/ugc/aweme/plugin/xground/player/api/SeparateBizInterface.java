package com.ss.android.ugc.aweme.plugin.xground.player.api;

import androidx.core.graphics.drawable.IconCompat;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.plugin.xground.player.api.auth.realname.RealNameConfig;

/* loaded from: classes35.dex */
public interface SeparateBizInterface {
    void addShortCut(String str, String str2, IconCompat iconCompat, String str3, String str4, boolean z, DependCallBack dependCallBack);

    void cloudGameRealName(FragmentActivity fragmentActivity, RealNameConfig realNameConfig, DependCallBack dependCallBack, BusinessListener businessListener);

    boolean isShortcutExist(String str, String str2);

    void preloadScene(XplaySceneConfig xplaySceneConfig);

    void showShortcutGuideDialog();

    void updateShortcut(String str, String str2, IconCompat iconCompat, String str3, String str4, DependCallBack dependCallBack);
}
