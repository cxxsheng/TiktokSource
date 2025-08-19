package com.bytedance.bdp.app.onecard.init.lynx;

import android.app.Application;
import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.lynx.tasm.IDynamicHandler;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.behavior.BehaviorBundle;
import com.lynx.tasm.behavior.ui.background.BackgroundImageLoader;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.lynx.tasm.provider.ResProvider;

/* loaded from: classes26.dex */
public interface OneCardLynxInitConfigService extends IBdpService {
    BehaviorBundle behaviorBundle();

    Application getApplication();

    BackgroundImageLoader getBackgroundImageLoader();

    IDynamicHandler getDynamicHandler();

    ResProvider getResProvider(Context context);

    boolean isEnableDebug();

    INativeLibraryLoader nativeLibraryLoader();

    AbsTemplateProvider templateProvider();

    boolean useLynxImage();
}
