package com.bytedance.oscar.module.actor.business;

import X.AbstractC372720Ecd;
import X.AbstractC810620VkH;
import X.AbstractC858420XfB;
import X.C823920WDr;
import X.C858180Xen;
import X.C858230Xes;
import X.InterfaceC810640VkJ;
import X.InterfaceC824000WDz;
import X.InterfaceC856790XcY;
import X.InterfaceC857810XeC;
import X.InterfaceC858250Xeu;
import X.WindowCallbackC1907240zcd;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.screen.ScreenUtils;
import com.bytedance.oscar.common.view.AppWindows;
import com.bytedance.oscar.common.view.MotionTransform;
import com.bytedance.oscar.filecache.extension.FileExtensionKt;
import com.bytedance.oscar.filecache.service.FileCacheService;
import com.bytedance.oscar.filecache.strategy.CleanStrategies;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.module.p015case.PlayCase;
import com.bytedance.oscar.module.portal.BasePortalModule;
import com.bytedance.oscar.reporter.OkHttpReporter;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class ActorModule extends BasePortalModule implements InterfaceC824000WDz {
    public static final C858230Xes Companion = new Object() { // from class: X.0Xes
    };
    public boolean isReplaying;

    public boolean isReplaying() {
        return this.isReplaying;
    }

    @Override // com.bytedance.oscar.module.portal.BasePortalModule
    public AbstractC810620VkH reporter() {
        return new OkHttpReporter() { // from class: X.0Vll
        };
    }

    @Override // com.bytedance.oscar.module.portal.BasePortalModule, X.InterfaceC856930Xcm
    public InterfaceC856790XcY taskFactory() {
        return new InterfaceC856790XcY() { // from class: X.0Xeg
            public final C827700WSf a = new C827700WSf("ACTOR");

            @Override // X.C0WT6
            public final C827700WSf getProperty() {
                return this.a;
            }

            @Override // X.InterfaceC856790XcY
            public final InterfaceC856780XcX LJFF() {
                final C827700WSf c827700WSf = this.a;
                return new AbstractC858210Xeq(c827700WSf) { // from class: X.0Xeh
                    @Override // X.InterfaceC856810Xca
                    public final Unit run() {
                        LLog.LIZIZ("ActorTask", "ActorTask load success", new Object[0]);
                        return Unit.INSTANCE;
                    }
                };
            }
        };
    }

    @Override // com.bytedance.oscar.module.portal.BasePortalModule, X.InterfaceC856930Xcm
    public void install() {
        LLog.LIZIZ("ActorModule", "ActorModule onInstall", new Object[0]);
    }

    @Override // com.bytedance.oscar.module.portal.BasePortalModule
    public InterfaceC857810XeC fileCacheDir() {
        FileCacheService fileCacheService = FileCacheService.LJI;
        Lazy lazy = CleanStrategies.LIZIZ;
        KProperty[] kPropertyArr = CleanStrategies.LIZ;
        InterfaceC857810XeC interfaceC857810XeCLIZ = FileCacheService.LIZ(fileCacheService, "director", (AbstractC372720Ecd) lazy.getValue());
        FileExtensionKt.LIZ(interfaceC857810XeCLIZ.toFile());
        return interfaceC857810XeCLIZ;
    }

    @Override // X.InterfaceC824000WDz
    public void setReplaying(boolean z) {
        this.isReplaying = z;
    }

    @Override // com.bytedance.oscar.module.portal.BasePortalModule
    public InterfaceC810640VkJ createInfo(File file) {
        return new InterfaceC810640VkJ() { // from class: X.0Xev
        };
    }

    @Override // X.InterfaceC824000WDz
    public void startReplay(String str) {
        String str2;
        List<? extends AbstractC858420XfB> list;
        LLog.LIZIZ("ActorModule", "startReplay", new Object[0]);
        C823920WDr.LIZ("开始回放操作");
        this.isReplaying = true;
        WindowCallbackC1907240zcd windowCallbackC1907240zcd = C858180Xen.LIZ;
        InterfaceC857810XeC fileMgr = getFileMgr();
        C858180Xen.LJ = new InterfaceC858250Xeu() { // from class: X.0Xea
            @Override // X.InterfaceC858250Xeu
            public final void onDone() {
                LLog.LIZIZ("ActorModule", "finish replay", new Object[0]);
                C823920WDr.LIZ("finish replay success!");
                this.LIZ.isReplaying = false;
            }

            @Override // X.InterfaceC858250Xeu
            public final void onError(String str3) {
                LLog.LIZIZ("ActorModule", "error replay", new Object[0]);
                this.LIZ.isReplaying = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("replay failed:");
                sb.append(str3);
                C823920WDr.LIZ(StringBuilderCache.release(sb));
            }
        };
        WindowCallbackC1907240zcd windowCallbackC1907240zcdLJ = AppWindows.LJ();
        C858180Xen.LIZ = windowCallbackC1907240zcdLJ;
        if (windowCallbackC1907240zcdLJ == null) {
            LLog.LIZIZ("EventEmitter", "topWindow is null", new Object[0]);
        }
        String name = new File(str).getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("caseFile name:");
        sb.append(name);
        LLog.LIZIZ("EventEmitter", StringBuilderCache.release(sb), new Object[0]);
        PlayCase.Companion companion = PlayCase.LJI;
        if (name != null) {
            str2 = name;
        } else {
            str2 = "";
        }
        companion.getClass();
        PlayCase playCaseLIZIZ = PlayCase.Companion.LIZIZ(fileMgr, str2);
        if (playCaseLIZIZ != null && (list = playCaseLIZIZ.LIZLLL) != null) {
            C858180Xen.LJFF = new MotionTransform(playCaseLIZIZ.LIZIZ, playCaseLIZIZ.LIZJ, ScreenUtils.LJ(), ScreenUtils.LIZIZ(), playCaseLIZIZ.LJFF);
            C858180Xen.LIZJ = list;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("actions size: ");
            sb2.append(C858180Xen.LIZJ.size());
            LLog.LIZIZ("EventEmitter", StringBuilderCache.release(sb2), new Object[0]);
            if (C858180Xen.LIZJ.isEmpty()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(name);
                sb3.append("没有回放的actions");
                LLog.LIZJ("EventEmitter", StringBuilderCache.release(sb3), new Object[0]);
                InterfaceC858250Xeu interfaceC858250Xeu = C858180Xen.LJ;
                if (interfaceC858250Xeu != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(name);
                    sb4.append("没有回放的actions");
                    interfaceC858250Xeu.onError(StringBuilderCache.release(sb4));
                }
                C858180Xen.LIZ();
                return;
            }
            C858180Xen.LIZIZ();
        }
    }
}
