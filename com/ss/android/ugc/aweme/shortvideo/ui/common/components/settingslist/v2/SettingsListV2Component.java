package com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2;

import X.C0SRB;
import X.C0T4D;
import X.C0TA2;
import X.C0TAB;
import X.C0TAH;
import X.C0TAP;
import X.C0TC3;
import X.C0TEA;
import X.C0TEB;
import X.C0TED;
import X.C0TEE;
import X.C0TMB;
import X.C1CTW;
import X.C1FTD;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C747000TBv;
import X.C747490TDs;
import X.C747530TDw;
import X.C758940Tj7;
import X.C759820TkX;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC746800TBb;
import X.InterfaceC746870TBi;
import X.InterfaceC746880TBj;
import X.InterfaceC747030TBy;
import Y.ACListenerS0S0210000_2;
import Y.AObjectS156S0100000_18;
import Y.AObjectS288S0100000_18;
import android.app.Activity;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelTextTitleBarHeader;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.BaseSettingsManager;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.display.AdvanceSettingsPanel;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.FuncNoticeType;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.scheduledpublish.ScheduledPublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorDataManager;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SettingsListV2Component extends UISlotComponent<InterfaceC746870TBi, SettingsListV2Scene, C0TED, C0TEE> implements InterfaceC746870TBi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final Lazy h;
    public final Function0<C0TED> i;
    public final Function0<C0TEE> j;
    public final String k;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0TED> getDefaultStates() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.k;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0TEE> getSceneActions() {
        return this.j;
    }

    public final PublishPageParams t0() {
        return (PublishPageParams) this.b.getValue(this, l[0]);
    }

    public final BaseSettingsManager u0() {
        return (BaseSettingsManager) this.h.getValue();
    }

    @Override // X.InterfaceC746870TBi
    public final void Uv0() {
        C0TC3 c0tc3 = (C0TC3) this.g.getValue(this, l[7]);
        if (c0tc3 != null) {
            c0tc3.CY0();
        }
    }

    public final PagePublish s0() {
        FeatureConfig featureConfig = t0().a.getFeatureConfig();
        if (featureConfig != null) {
            return featureConfig.getPagePublish();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final void Ib() {
        ?? next;
        InterfaceC746880TBj interfaceC746880TBj;
        C0TA2 c0ta2;
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            InterfaceC746880TBj interfaceC746880TBj2 = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
                if (!(obj instanceof InterfaceC746880TBj)) {
                    obj = null;
                }
                InterfaceC746880TBj interfaceC746880TBj3 = (InterfaceC746880TBj) obj;
                if (interfaceC746880TBj3 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC746880TBj) {
                        interfaceC746880TBj2 = next;
                    }
                    interfaceC746880TBj = interfaceC746880TBj2;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (interfaceC746880TBj == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = interfaceC746880TBj;
                    }
                    ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                    if (interfaceC746880TBj == null) {
                        return;
                    }
                } else {
                    interfaceC746880TBj = interfaceC746880TBj3;
                }
                interfaceC746880TBj.Ib();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final LiveData<Pair<PermissionWrapper, C1FTD>> Lq0() {
        C0TAH c0tah;
        ?? next;
        C0TA2 c0ta2;
        MutableLiveData mutableLiveDataLJIIJJI;
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            c0tah = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(C0TAH.class);
                if (!(obj instanceof C0TAH)) {
                    obj = null;
                }
                C0TAH c0tah2 = (C0TAH) obj;
                if (c0tah2 != null) {
                    c0tah = c0tah2;
                } else {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof C0TAH) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof C0TAH) {
                        c0tah = next;
                    }
                    c0tah = c0tah;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (c0tah == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = c0tah;
                    }
                    ((HashMap) map).put(C0TAH.class, c0ta2);
                }
            }
        }
        if (c0tah == null || (mutableLiveDataLJIIJJI = c0tah.LJIIJJI()) == null) {
            return new MutableLiveData();
        }
        return mutableLiveDataLJIIJJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final void RZ() {
        ?? next;
        InterfaceC746880TBj interfaceC746880TBj;
        C0TA2 c0ta2;
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            InterfaceC746880TBj interfaceC746880TBj2 = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
                if (!(obj instanceof InterfaceC746880TBj)) {
                    obj = null;
                }
                InterfaceC746880TBj interfaceC746880TBj3 = (InterfaceC746880TBj) obj;
                if (interfaceC746880TBj3 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC746880TBj) {
                        interfaceC746880TBj2 = next;
                    }
                    interfaceC746880TBj = interfaceC746880TBj2;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (interfaceC746880TBj == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = interfaceC746880TBj;
                    }
                    ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                    if (interfaceC746880TBj == null) {
                        return;
                    }
                } else {
                    interfaceC746880TBj = interfaceC746880TBj3;
                }
                interfaceC746880TBj.LJIIIZ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final MutableLiveData<Boolean> Sa() {
        InterfaceC746880TBj interfaceC746880TBj;
        ?? next;
        C0TA2 c0ta2;
        MutableLiveData<Boolean> mutableLiveDataSa;
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            interfaceC746880TBj = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
                if (!(obj instanceof InterfaceC746880TBj)) {
                    obj = null;
                }
                InterfaceC746880TBj interfaceC746880TBj2 = (InterfaceC746880TBj) obj;
                if (interfaceC746880TBj2 != null) {
                    interfaceC746880TBj = interfaceC746880TBj2;
                } else {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC746880TBj) {
                        interfaceC746880TBj = next;
                    }
                    interfaceC746880TBj = interfaceC746880TBj;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (interfaceC746880TBj == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = interfaceC746880TBj;
                    }
                    ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                }
            }
        }
        if (interfaceC746880TBj != null && (mutableLiveDataSa = interfaceC746880TBj.Sa()) != null) {
            return mutableLiveDataSa;
        }
        return new MutableLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final MutableLiveData<Boolean> isPoiAdd() {
        InterfaceC746880TBj interfaceC746880TBj;
        ?? next;
        C0TA2 c0ta2;
        MutableLiveData<Boolean> mutableLiveDataIsPoiAdd;
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            interfaceC746880TBj = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
                if (!(obj instanceof InterfaceC746880TBj)) {
                    obj = null;
                }
                InterfaceC746880TBj interfaceC746880TBj2 = (InterfaceC746880TBj) obj;
                if (interfaceC746880TBj2 != null) {
                    interfaceC746880TBj = interfaceC746880TBj2;
                } else {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC746880TBj) {
                        interfaceC746880TBj = next;
                    }
                    interfaceC746880TBj = interfaceC746880TBj;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (interfaceC746880TBj == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = interfaceC746880TBj;
                    }
                    ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                }
            }
        }
        if (interfaceC746880TBj != null && (mutableLiveDataIsPoiAdd = interfaceC746880TBj.isPoiAdd()) != null) {
            return mutableLiveDataIsPoiAdd;
        }
        return new MutableLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final boolean j3() {
        ?? next;
        C0TA2 c0ta2;
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            C0TAP c0tap = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(C0TAP.class);
                if (!(obj instanceof C0TAP)) {
                    obj = null;
                }
                C0TAP c0tap2 = (C0TAP) obj;
                if (c0tap2 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof C0TAP) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof C0TAP) {
                        c0tap = next;
                    }
                    c0tap2 = c0tap;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (c0tap2 == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = c0tap2;
                    }
                    ((HashMap) map).put(C0TAP.class, c0ta2);
                    if (c0tap2 == null) {
                        return false;
                    }
                }
                c0tap2.j3();
                return false;
            }
            return false;
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yT9;
        C694510R5y c694510R5yT92;
        super.onCreate();
        if (C0T4D.LIZ()) {
            InterfaceC747030TBy interfaceC747030TBy = (InterfaceC747030TBy) this.f.getValue(this, l[6]);
            if (interfaceC747030TBy != null && (c694510R5yT92 = interfaceC747030TBy.T9()) != null) {
                c694510R5yT92.observe(this, new AObjectS288S0100000_18(this, 12));
            }
        } else {
            DraftAndPublishApi draftAndPublishApi = (DraftAndPublishApi) this.e.getValue(this, l[5]);
            if (draftAndPublishApi != null && (c694510R5yT9 = draftAndPublishApi.T9()) != null) {
                c694510R5yT9.observe(this, new AObjectS288S0100000_18(this, 13));
            }
        }
        ((C0SRB) this.d.getValue(this, l[3])).LIZ.observe(this, new AObjectS288S0100000_18(this, 14));
    }

    @Override // X.InterfaceC746870TBi
    public final AnchorTransData vk1() {
        Object next;
        C0TA2 c0ta2;
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            if (!c747000TBv.LIZ) {
                return null;
            }
            Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
            if (!(obj instanceof InterfaceC746880TBj)) {
                obj = null;
            }
            InterfaceC746880TBj interfaceC746880TBj = (InterfaceC746880TBj) obj;
            if (interfaceC746880TBj == null) {
                Iterator<T> it = c747000TBv.LIZIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC746880TBj)) {
                    next = null;
                }
                interfaceC746880TBj = (InterfaceC746880TBj) next;
                Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                if (interfaceC746880TBj == null) {
                    c0ta2 = C747000TBv.LIZLLL;
                } else {
                    c0ta2 = interfaceC746880TBj;
                }
                ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                if (interfaceC746880TBj == null) {
                    return null;
                }
            }
            AnchorUpdater anchorUpdaterLJFF = interfaceC746880TBj.LJFF();
            if (anchorUpdaterLJFF == null) {
                return null;
            }
            return anchorUpdaterLJFF.getValue();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SettingsListV2Component.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SettingsListV2Component.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SettingsListV2Component.class, "navigatorManager", "getNavigatorManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/NavigatorManager;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SettingsListV2Component.class, "componentLoadConditions", "getComponentLoadConditions()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/ComponentLoadConditions;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SettingsListV2Component.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SettingsListV2Component.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(SettingsListV2Component.class, "publishPageStateApi", "getPublishPageStateApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/pagestate/PublishPageStateApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(SettingsListV2Component.class, "bottomBarComponent", "getBottomBarComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/bottombar/BottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // X.InterfaceC746870TBi
    public final void AZ0() throws UnsupportedBranchException {
        Object next;
        C0TA2 c0ta2;
        AnchorChecker anchorChecker;
        if (EditorPerfOptSwitch.LIZ().getPublishAnchorForceCheckOpt()) {
            AnchorDataManager anchorDataManager = AnchorDataManager.LIZ;
            PublishData publishData = t0().a;
            if (!(publishData instanceof EditModelPublishData)) {
                if (publishData instanceof CreationDataPublishData) {
                    if (!anchorDataManager.LIZJ(((CreationDataPublishData) publishData).getCreationData(), AFLambdaS375S0000000_18.get$arr$(112))) {
                        return;
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else {
                ((EditModelPublishData) publishData).getEditModel();
                throw new UnsupportedBranchException();
            }
        }
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            if (!c747000TBv.LIZ) {
                return;
            }
            Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
            if (!(obj instanceof InterfaceC746880TBj)) {
                obj = null;
            }
            InterfaceC746880TBj interfaceC746880TBj = (InterfaceC746880TBj) obj;
            if (interfaceC746880TBj == null) {
                Iterator<T> it = c747000TBv.LIZIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC746880TBj)) {
                    next = null;
                }
                interfaceC746880TBj = (InterfaceC746880TBj) next;
                Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                if (interfaceC746880TBj == null) {
                    c0ta2 = C747000TBv.LIZLLL;
                } else {
                    c0ta2 = interfaceC746880TBj;
                }
                ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                if (interfaceC746880TBj == null) {
                    return;
                }
            }
            AnchorUpdater anchorUpdaterLJFF = interfaceC746880TBj.LJFF();
            if (anchorUpdaterLJFF != null && (anchorChecker = anchorUpdaterLJFF.getAnchorChecker()) != null && !anchorChecker.isCheckSuccess()) {
                anchorUpdaterLJFF.setValue(null);
                AnchorDataManager anchorDataManager2 = AnchorDataManager.LIZ;
                PublishData publishData2 = t0().a;
                if (!(publishData2 instanceof EditModelPublishData)) {
                    if (publishData2 instanceof CreationDataPublishData) {
                        anchorDataManager2.LIZIZ(((CreationDataPublishData) publishData2).getCreationData());
                        return;
                    }
                    throw new IllegalStateException();
                }
                ((EditModelPublishData) publishData2).getEditModel();
                throw new UnsupportedBranchException();
            }
        }
    }

    public final void x0() {
        SettingUseDataMonitor.SettingUseMode settingUseMode;
        BaseSettingsManager baseSettingsManagerU0 = u0();
        baseSettingsManagerU0.getClass();
        ArrayList arrayList = new ArrayList(baseSettingsManagerU0.LIZJ());
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BasePublishSettingItem basePublishSettingItem = (BasePublishSettingItem) it.next();
            PublishSettingName publishSettingName = basePublishSettingItem.LJIJ().LIZ;
            DisplayPosition value = basePublishSettingItem.LJIJJLI().getValue();
            if (value == null) {
                value = DisplayPosition.NONE;
            }
            Integer value2 = basePublishSettingItem.LJI.getValue();
            C747530TDw c747530TDw = basePublishSettingItem.LJII;
            SettingUseDataMonitor settingUseDataMonitorLJIJJ = basePublishSettingItem.LJIJJ();
            Boolean bool = settingUseDataMonitorLJIJJ.LIZJ;
            Pair<Boolean, String> pairLIZ = settingUseDataMonitorLJIJJ.LIZ();
            boolean zBooleanValue = pairLIZ.getFirst().booleanValue();
            String second = pairLIZ.getSecond();
            if (bool == null) {
                settingUseMode = SettingUseDataMonitor.SettingUseMode.UN_INIT;
            } else if (!zBooleanValue) {
                settingUseMode = SettingUseDataMonitor.SettingUseMode.CLOSE;
            } else if (!bool.booleanValue()) {
                settingUseMode = SettingUseDataMonitor.SettingUseMode.OPEN_BY_USER;
            } else {
                settingUseMode = SettingUseDataMonitor.SettingUseMode.OPEN_BY_DEFAULT;
            }
            arrayList2.add(new C0TEA(publishSettingName, value, value2, c747530TDw, new C0TEB(settingUseMode, second)));
        }
        ThreadExtensionKt.LIZIZ(new ALambdaS543S0200000_18(this, (SettingsListV2Component) arrayList2, (List<C747490TDs>) 19));
    }

    @Override // X.InterfaceC746870TBi
    public final void ei0(FuncNoticeType funcNoticeType) {
        AdvanceSettingsPanel.Companion companion = AdvanceSettingsPanel.Companion;
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        BaseSettingsManager baseSettingsManagerU0 = u0();
        companion.getClass();
        AdvanceSettingsPanel.Companion.LIZ((AppCompatActivity) activityLJ, baseSettingsManagerU0, funcNoticeType, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final void F30(Pair<PermissionWrapper, ? extends C1FTD> pair) {
        ?? next;
        C0TAH c0tah;
        C0TA2 c0ta2;
        Intrinsics.checkNotNullParameter(pair, "pair");
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            C0TAH c0tah2 = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(C0TAH.class);
                if (!(obj instanceof C0TAH)) {
                    obj = null;
                }
                C0TAH c0tah3 = (C0TAH) obj;
                if (c0tah3 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof C0TAH) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof C0TAH) {
                        c0tah2 = next;
                    }
                    c0tah = c0tah2;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (c0tah == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = c0tah;
                    }
                    ((HashMap) map).put(C0TAH.class, c0ta2);
                    if (c0tah == null) {
                        return;
                    }
                } else {
                    c0tah = c0tah3;
                }
                c0tah.LJIILIIL(pair);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final void JH0(AObjectS156S0100000_18 observer) {
        ?? next;
        InterfaceC746880TBj interfaceC746880TBj;
        C0TA2 c0ta2;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            InterfaceC746880TBj interfaceC746880TBj2 = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
                if (!(obj instanceof InterfaceC746880TBj)) {
                    obj = null;
                }
                InterfaceC746880TBj interfaceC746880TBj3 = (InterfaceC746880TBj) obj;
                if (interfaceC746880TBj3 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC746880TBj) {
                        interfaceC746880TBj2 = next;
                    }
                    interfaceC746880TBj = interfaceC746880TBj2;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (interfaceC746880TBj == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = interfaceC746880TBj;
                    }
                    ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                    if (interfaceC746880TBj == null) {
                        return;
                    }
                } else {
                    interfaceC746880TBj = interfaceC746880TBj3;
                }
                AnchorUpdater anchorUpdaterLJFF = interfaceC746880TBj.LJFF();
                if (anchorUpdaterLJFF != null) {
                    anchorUpdaterLJFF.LIZ(this, observer);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final void hh1(AnchorTransData anchor) {
        ?? next;
        InterfaceC746880TBj interfaceC746880TBj;
        C0TA2 c0ta2;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            InterfaceC746880TBj interfaceC746880TBj2 = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
                if (!(obj instanceof InterfaceC746880TBj)) {
                    obj = null;
                }
                InterfaceC746880TBj interfaceC746880TBj3 = (InterfaceC746880TBj) obj;
                if (interfaceC746880TBj3 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC746880TBj) {
                        interfaceC746880TBj2 = next;
                    }
                    interfaceC746880TBj = interfaceC746880TBj2;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (interfaceC746880TBj == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = interfaceC746880TBj;
                    }
                    ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                    if (interfaceC746880TBj == null) {
                        return;
                    }
                } else {
                    interfaceC746880TBj = interfaceC746880TBj3;
                }
                AnchorUpdater anchorUpdaterLJFF = interfaceC746880TBj.LJFF();
                if (anchorUpdaterLJFF != null) {
                    anchorUpdaterLJFF.setValue(anchor);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final void onSaveDraft(PublishOutput output) {
        ?? next;
        InterfaceC746880TBj interfaceC746880TBj;
        C0TA2 c0ta2;
        Intrinsics.checkNotNullParameter(output, "output");
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            InterfaceC746880TBj interfaceC746880TBj2 = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
                if (!(obj instanceof InterfaceC746880TBj)) {
                    obj = null;
                }
                InterfaceC746880TBj interfaceC746880TBj3 = (InterfaceC746880TBj) obj;
                if (interfaceC746880TBj3 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC746880TBj) {
                        interfaceC746880TBj2 = next;
                    }
                    interfaceC746880TBj = interfaceC746880TBj2;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (interfaceC746880TBj == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = interfaceC746880TBj;
                    }
                    ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                    if (interfaceC746880TBj == null) {
                        return;
                    }
                } else {
                    interfaceC746880TBj = interfaceC746880TBj3;
                }
                interfaceC746880TBj.onSaveDraft(output);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // X.InterfaceC746870TBi
    public final void hd1(boolean z) {
        C0TAP c0tap;
        Object next;
        C0TA2 c0ta2;
        ?? next2;
        C0TAP c0tap2;
        C0TA2 c0ta22;
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            c0tap = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(C0TAB.class);
                if (!(obj instanceof C0TAB)) {
                    obj = null;
                }
                C0TAB c0tab = (C0TAB) obj;
                if (c0tab == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof C0TAB) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof C0TAB)) {
                        next = null;
                    }
                    c0tab = (C0TAB) next;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (c0tab == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = c0tab;
                    }
                    ((HashMap) map).put(C0TAB.class, c0ta2);
                    if (c0tab != null) {
                    }
                }
                c0tab.LIZIZ(z);
            }
        }
        C747000TBv c747000TBv2 = u0().LIZLLL;
        synchronized (c747000TBv2) {
            if (c747000TBv2.LIZ) {
                Object obj2 = ((HashMap) c747000TBv2.LIZJ).get(C0TAP.class);
                if (!(obj2 instanceof C0TAP)) {
                    obj2 = null;
                }
                C0TAP c0tap3 = (C0TAP) obj2;
                if (c0tap3 == null) {
                    Iterator it2 = c747000TBv2.LIZIZ.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (((BasePublishSettingItem) next2).LJIIZILJ() instanceof C0TAP) {
                                break;
                            }
                        } else {
                            next2 = 0;
                            break;
                        }
                    }
                    if (next2 instanceof C0TAP) {
                        c0tap = next2;
                    }
                    c0tap2 = c0tap;
                    Map<Class<?>, C0TA2> map2 = c747000TBv2.LIZJ;
                    if (c0tap2 == null) {
                        c0ta22 = C747000TBv.LIZLLL;
                    } else {
                        c0ta22 = c0tap2;
                    }
                    ((HashMap) map2).put(C0TAP.class, c0ta22);
                    if (c0tap2 == null) {
                        return;
                    }
                } else {
                    c0tap2 = c0tap3;
                }
                c0tap2.LIZIZ(z);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsListV2Component(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        C680170QfM.LIZ(diContainer, C758940Tj7.class);
        this.c = C680170QfM.LIZ(diContainer, C759820TkX.class);
        this.d = C680170QfM.LIZ(diContainer, C0SRB.class);
        C680170QfM.LIZIZ(diContainer, C0TMB.class);
        this.e = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC747030TBy.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0TC3.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 216));
        this.i = new ALambdaS849S0100000_18(this, 214);
        this.j = new ALambdaS849S0100000_18(this, 215);
        this.k = "SettingsListComponentV2";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final <T> void hG0(Class<T> clazz, Function1<? super T, Unit> block) {
        T next;
        InterfaceC746880TBj interfaceC746880TBj;
        C0TA2 c0ta2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(block, "block");
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            InterfaceC746880TBj interfaceC746880TBj2 = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
                if (!(obj instanceof InterfaceC746880TBj)) {
                    obj = null;
                }
                InterfaceC746880TBj interfaceC746880TBj3 = (InterfaceC746880TBj) obj;
                if (interfaceC746880TBj3 == null) {
                    Iterator<T> it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                                break;
                            }
                        } else {
                            next = (T) null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC746880TBj) {
                        interfaceC746880TBj2 = next;
                    }
                    interfaceC746880TBj = interfaceC746880TBj2;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (interfaceC746880TBj == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = interfaceC746880TBj;
                    }
                    ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                    if (interfaceC746880TBj == null) {
                        return;
                    }
                } else {
                    interfaceC746880TBj = interfaceC746880TBj3;
                }
                interfaceC746880TBj.LJII(clazz, block);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // X.InterfaceC746870TBi
    public final void mm0(AVChallenge aVChallenge, boolean z) {
        ?? next;
        InterfaceC746800TBb interfaceC746800TBb;
        C0TA2 c0ta2;
        if (aVChallenge == null) {
            return;
        }
        C747000TBv c747000TBv = u0().LIZLLL;
        synchronized (c747000TBv) {
            InterfaceC746800TBb interfaceC746800TBb2 = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746800TBb.class);
                if (!(obj instanceof InterfaceC746800TBb)) {
                    obj = null;
                }
                InterfaceC746800TBb interfaceC746800TBb3 = (InterfaceC746800TBb) obj;
                if (interfaceC746800TBb3 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746800TBb) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC746800TBb) {
                        interfaceC746800TBb2 = next;
                    }
                    interfaceC746800TBb = interfaceC746800TBb2;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (interfaceC746800TBb == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = interfaceC746800TBb;
                    }
                    ((HashMap) map).put(InterfaceC746800TBb.class, c0ta2);
                    if (interfaceC746800TBb == null) {
                        return;
                    }
                } else {
                    interfaceC746800TBb = interfaceC746800TBb3;
                }
                interfaceC746800TBb.LJI(aVChallenge, z);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v61, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC746870TBi
    public final void qm(final long j, final Function1<? super Long, Unit> updatePublishTimeCallBack) {
        boolean z;
        long jCurrentTimeMillis;
        boolean z2;
        int i;
        Intrinsics.checkNotNullParameter(updatePublishTimeCallBack, "updatePublishTimeCallBack");
        final boolean z3 = t0().a.getBusinessType().LIZIZ;
        C1CTW c1ctw = C1CTW.LIZ;
        final Activity context = C2274291DtI.LJ(this);
        Intrinsics.checkNotNullParameter(context, "context");
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        Long lValueOf = Long.valueOf(timeManager.getCurrentTime());
        if (lValueOf.longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jCurrentTimeMillis = lValueOf.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j2 = 60000;
        C1CTW.LIZIZ = (jCurrentTimeMillis / j2) * j2;
        if (j > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d209e, (ViewGroup) null);
        final DuxPicker duxPicker = (DuxPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u6__res_0x7f0a8abb);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u6_);
        if (z2 && !z3) {
            i = 0;
        } else {
            i = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        duxPicker.setFocusable(true);
        duxPicker.setFocusableInTouchMode(true);
        duxPicker.setImportantForAccessibility(1);
        BasicPanelTextTitleBarHeader basicPanelTextTitleBarHeader = new BasicPanelTextTitleBarHeader(context);
        basicPanelTextTitleBarHeader.setForceSupportSwipeToClose(false);
        DuxTextTitleBar titleBar = basicPanelTextTitleBarHeader.getTitleBar();
        float f = 10;
        titleBar.getStartText().setPadding(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        IMExtKt.setLeftMargin(titleBar.getStartText(), 0);
        titleBar.getEndText().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
        IMExtKt.LJIILJJIL(titleBar.getEndText(), 0);
        titleBar.setStartText(context.getString(R.string.__res_0x7f117236));
        titleBar.setTitle(context.getString(R.string.__res_0x7f11723d));
        titleBar.setEndText(context.getString(R.string.__res_0x7f117237));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            titleBar.setEndTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (C1CTW.LIZLLL()) {
            float f2 = 16;
            titleBar.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        } else {
            float f3 = 36;
            titleBar.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
        titleBar.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Wf7
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View v, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(v, info);
                info.setContentDescription(context.getString(R.string.__res_0x7f11723d));
            }
        });
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.header(basicPanelTextTitleBarHeader);
        Intrinsics.checkNotNull(viewInflate);
        builder.content(viewInflate);
        builder.isExpandable(false);
        builder.adaptNavBarColor(true, null);
        builder.backgroundDimEnable(true);
        builder.LJJIII = true;
        builder.allowHeaderFloating(false);
        builder.LJIJ = true;
        final DuxBasicPanel duxBasicPanelBuild = builder.build();
        Intrinsics.checkNotNull(duxPicker);
        c1ctw.LIZIZ(duxPicker, j, context, true);
        basicPanelTextTitleBarHeader.getTitleBar().setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.0TEG
            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onBackClick(View view) {
                ScheduledPublishHelper.LIZJ("cancel", z3);
                duxBasicPanelBuild.dismissAllowingStateLoss();
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x00f4  */
            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onEndBtnClick(android.view.View r20) {
                /*
                    Method dump skipped, instructions count: 300
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0TEG.onEndBtnClick(android.view.View):void");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS0S0210000_2(updatePublishTimeCallBack, z3, duxBasicPanelBuild, 18));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setFocusable(true);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(true);
        if (context instanceof FragmentActivity) {
            duxBasicPanelBuild.show(((FragmentActivity) context).getSupportFragmentManager(), "PUBLISH_TIME_PICKER_PANEL");
            ScheduledPublishHelper.LIZLLL(z3);
        }
    }
}
