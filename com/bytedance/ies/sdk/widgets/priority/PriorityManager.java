package com.bytedance.ies.sdk.widgets.priority;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.ies.sdk.widgets.priority.PriorityModule;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;

/* loaded from: classes46.dex */
public class PriorityManager {
    public PriorityModule currentModule;
    public PriorityModule defaultModule;
    public PriorityModule diffModule;
    public final Gson gson;

    public static class WidgetPriorityManagerHolder {
        public static final PriorityManager instance = new PriorityManager();
    }

    public static PriorityManager getInstance() {
        return WidgetPriorityManagerHolder.instance;
    }

    public PriorityModule getPriorityModule() {
        return this.currentModule;
    }

    public PriorityManager() {
        this.gson = new Gson();
    }

    public void initDefaultPriority(Context context) {
        boolean zIsNewPriority = WidgetService.getInstance().isNewPriority();
        WidgetService widgetService = WidgetService.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initDefaultPriority ");
        sb.append(zIsNewPriority);
        widgetService.aLogI("【widget】", StringBuilderCache.release(sb));
        if (zIsNewPriority && this.defaultModule == null) {
            this.defaultModule = (PriorityModule) getFromAssets(context, "widget_default_priority.json", PriorityModule.class);
        }
    }

    public void updateDiffConfig(PriorityModule priorityModule) {
        PriorityModule priorityModule2;
        boolean zIsNewPriority = WidgetService.getInstance().isNewPriority();
        WidgetService.getInstance().aLogI("【widget】", "updateDiffConfig " + zIsNewPriority);
        if (zIsNewPriority && this.diffModule == null && priorityModule != null && (priorityModule2 = this.defaultModule) != null) {
            this.diffModule = priorityModule;
            try {
                this.currentModule = (PriorityModule) priorityModule2.clone();
            } catch (CloneNotSupportedException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sd.wid.pri7.PriorityManager", "updateDiffConfig", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            mergeScene(this.currentModule, priorityModule);
        }
    }

    private String getStringFromAssets(Context context, String str) throws IOException {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            String str2 = new String(bArr, "UTF-8");
            try {
                inputStreamOpen.close();
                return str2;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sd.wid.pri7.PriorityManager", "getStringFromAssets", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return str2;
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.ie.sd.wid.pri7.PriorityManager", "getStringFromAssets", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                        return "";
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.sd.wid.pri7.PriorityManager", "getStringFromAssets", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return "";
                    }
                }
                return "";
            } catch (Throwable th2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                        throw th2;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ie.sd.wid.pri7.PriorityManager", "getStringFromAssets", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        throw th2;
                    }
                }
                throw th2;
            }
        }
    }

    private void mergeScene(PriorityModule priorityModule, PriorityModule priorityModule2) {
        WidgetService.getInstance().aLogI("【widget】", "mergeScene");
        if (priorityModule2 != null && priorityModule != null && !priorityModule2.isEmpty() && !priorityModule.isEmpty()) {
            for (PriorityModule.WidgetScene widgetScene : priorityModule2.scenes) {
                if (!TextUtils.isEmpty(widgetScene.sceneName)) {
                    for (String str : widgetScene.sceneName.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                        PriorityModule.WidgetScene scene = priorityModule.getScene(str);
                        try {
                            PriorityModule.WidgetScene widgetScene2 = (PriorityModule.WidgetScene) widgetScene.clone();
                            widgetScene2.sceneName = str;
                            mergeSceneInner(priorityModule, widgetScene2, scene);
                        } catch (CloneNotSupportedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.sd.wid.pri7.PriorityManager", "mergeScene", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void mergeGroup(PriorityModule.WidgetScene widgetScene, List<PriorityModule.Opportunity> list) {
        if (list != null && !list.isEmpty() && widgetScene != null) {
            for (PriorityModule.Opportunity opportunity : list) {
                if (opportunity.isValidate()) {
                    for (PriorityModule.WidgetGroup widgetGroup : opportunity.groups) {
                        PriorityModule.WidgetGroup group = opportunity.getGroup(widgetGroup.groupName);
                        String str = widgetGroup.operator;
                        if (str != null) {
                            str.getClass();
                            switch (str.hashCode()) {
                                case -934610812:
                                    if (!str.equals("remove") || group == null) {
                                        break;
                                    } else {
                                        group.removeWidgets(widgetGroup.widgets);
                                        break;
                                    }
                                    break;
                                case 96417:
                                    if (str.equals("add")) {
                                        if (group == null) {
                                            opportunity.addGroup(widgetGroup);
                                            break;
                                        } else {
                                            group.addWidgets(widgetGroup.widgets);
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                case 94746189:
                                    if (!str.equals("clear") || group == null) {
                                        break;
                                    } else {
                                        opportunity.removeGroup(widgetGroup.groupName);
                                        break;
                                    }
                                case 1094496948:
                                    if (!str.equals("replace") || group == null) {
                                        break;
                                    } else {
                                        opportunity.removeGroup(widgetGroup.groupName);
                                        opportunity.addGroup(widgetGroup);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }
                }
            }
        }
    }

    private <T> T getFromAssets(Context context, String str, Class<T> cls) throws IOException {
        InputStreamReader inputStreamReader;
        try {
            try {
                inputStreamReader = new InputStreamReader(context.getAssets().open(str));
                try {
                    T t2 = (T) this.gson.fromJson((Reader) inputStreamReader, (Class) cls);
                    inputStreamReader.close();
                    return t2;
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ie.sd.wid.pri7.PriorityManager", "gfass", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                            return null;
                        }
                        return null;
                    } catch (Throwable th2) {
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                                throw th2;
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.sd.wid.pri7.PriorityManager", "gfass", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
            }
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.sd.wid.pri7.PriorityManager", "gfass", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void mergeSceneInner(PriorityModule priorityModule, PriorityModule.WidgetScene widgetScene, PriorityModule.WidgetScene widgetScene2) {
        String str = widgetScene.operator;
        if (str == null) {
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1068795718:
                if (str.equals("modify") && widgetScene2 != null) {
                    widgetScene2.frameLoadList = widgetScene.frameLoadList;
                    mergeGroup(widgetScene2, widgetScene.opportunity);
                    break;
                }
                break;
            case -934610812:
                if (str.equals("remove") && widgetScene2 != null) {
                    widgetScene2.removeGroups(widgetScene.opportunity);
                    break;
                }
                break;
            case 96417:
                if (str.equals("add")) {
                    if (widgetScene2 == null) {
                        priorityModule.addScene(widgetScene);
                        break;
                    } else {
                        widgetScene2.frameLoadList = widgetScene.frameLoadList;
                        mergeGroup(widgetScene2, widgetScene.opportunity);
                        break;
                    }
                }
                break;
            case 94746189:
                if (str.equals("clear") && widgetScene2 != null) {
                    priorityModule.removeScene(widgetScene.sceneName);
                    break;
                }
                break;
            case 1094496948:
                if (str.equals("replace") && widgetScene2 != null) {
                    priorityModule.removeScene(widgetScene.sceneName);
                    priorityModule.addScene(widgetScene);
                    break;
                }
                break;
        }
    }
}
