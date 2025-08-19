package com.ss.android.ugc.aweme.application;

import X.C1239710iFy;
import X.InterfaceC1239690iFw;
import X.InterfaceC1239720iFz;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.application.arrange_default.DefaultBootFinishArrangeProvider;
import com.ss.android.ugc.aweme.application.base.AwemeBootFinishTaskProvider;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.stage.IStage;
import com.ss.android.ugc.nimbleworker.stage.task.StageTaskWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AwemeBootFinishBootProvider implements IStage, InterfaceC1239690iFw {
    public static final AtomicBoolean _$Runtime$PresentOnce;
    public static final InterfaceC1239720iFz arrange;
    public static final C1239710iFy Companion = new Object() { // from class: X.0iFy
    };
    public static final AtomicBoolean created = new AtomicBoolean(false);
    public static final InterfaceC1239690iFw base = new AwemeBootFinishTaskProvider();

    @Override // com.ss.android.ugc.nimbleworker.stage.IStage
    public List<Task<?>> tasks() {
        if (_$Runtime$PresentOnce.compareAndSet(false, true)) {
            return tasks_$Runtime();
        }
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public List<LegoComponent> attachBaseContextAfterTasks() {
        ArrayList arrayList = new ArrayList();
        List<LegoComponent> listAttachBaseContextAfterTasks = base.attachBaseContextAfterTasks();
        if (listAttachBaseContextAfterTasks != null) {
            arrayList.addAll(listAttachBaseContextAfterTasks);
        }
        List<LegoComponent> listAttachBaseContextAfterTasks2 = arrange.attachBaseContextAfterTasks();
        if (listAttachBaseContextAfterTasks2 != null) {
            arrayList.addAll(listAttachBaseContextAfterTasks2);
        }
        return arrayList;
    }

    @Override // X.InterfaceC1239690iFw
    public List<LegoComponent> attachBaseContextTasks() {
        ArrayList arrayList = new ArrayList();
        InterfaceC1239720iFz interfaceC1239720iFz = arrange;
        interfaceC1239720iFz.LIZ();
        List<LegoComponent> listAttachBaseContextTasks = base.attachBaseContextTasks();
        if (listAttachBaseContextTasks != null) {
            arrayList.addAll(listAttachBaseContextTasks);
        }
        List<LegoComponent> listAttachBaseContextTasks2 = interfaceC1239720iFz.attachBaseContextTasks();
        if (listAttachBaseContextTasks2 != null) {
            arrayList.addAll(listAttachBaseContextTasks2);
        }
        return arrayList;
    }

    @Override // X.InterfaceC1239690iFw
    public List<LegoComponent> onCreateAfterTasks() {
        ArrayList arrayList = new ArrayList();
        List<LegoComponent> listOnCreateAfterTasks = base.onCreateAfterTasks();
        if (listOnCreateAfterTasks != null) {
            arrayList.addAll(listOnCreateAfterTasks);
        }
        List<LegoComponent> listOnCreateAfterTasks2 = arrange.onCreateAfterTasks();
        if (listOnCreateAfterTasks2 != null) {
            arrayList.addAll(listOnCreateAfterTasks2);
        }
        return arrayList;
    }

    @Override // X.InterfaceC1239690iFw
    public List<LegoComponent> onCreateBeforeTasks() {
        ArrayList arrayList = new ArrayList();
        List<LegoComponent> listOnCreateBeforeTasks = base.onCreateBeforeTasks();
        if (listOnCreateBeforeTasks != null) {
            arrayList.addAll(listOnCreateBeforeTasks);
        }
        List<LegoComponent> listOnCreateBeforeTasks2 = arrange.onCreateBeforeTasks();
        if (listOnCreateBeforeTasks2 != null) {
            arrayList.addAll(listOnCreateBeforeTasks2);
        }
        return arrayList;
    }

    @Override // X.InterfaceC1239690iFw
    public List<LegoComponent> onCreateEndTasks() {
        ArrayList arrayList = new ArrayList();
        List<LegoComponent> listOnCreateEndTasks = base.onCreateEndTasks();
        if (listOnCreateEndTasks != null) {
            arrayList.addAll(listOnCreateEndTasks);
        }
        List<LegoComponent> listOnCreateEndTasks2 = arrange.onCreateEndTasks();
        if (listOnCreateEndTasks2 != null) {
            arrayList.addAll(listOnCreateEndTasks2);
        }
        return arrayList;
    }

    @Override // X.InterfaceC1239690iFw
    public List<LegoComponent> onCreateTasks() {
        ArrayList arrayList = new ArrayList();
        List<LegoComponent> listOnCreateTasks = base.onCreateTasks();
        if (listOnCreateTasks != null) {
            arrayList.addAll(listOnCreateTasks);
        }
        List<LegoComponent> listOnCreateTasks2 = arrange.onCreateTasks();
        if (listOnCreateTasks2 != null) {
            arrayList.addAll(listOnCreateTasks2);
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0iFy] */
    static {
        InterfaceC1239720iFz interfaceC1239720iFzLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(BootFinishArrangeProvider.class, false);
        if (serviceFromMap != null) {
            interfaceC1239720iFzLIZJ = (InterfaceC1239720iFz) serviceFromMap;
        } else {
            interfaceC1239720iFzLIZJ = DefaultBootFinishArrangeProvider.LIZJ();
        }
        Intrinsics.checkNotNullExpressionValue(interfaceC1239720iFzLIZJ, "getService(...)");
        arrange = interfaceC1239720iFzLIZJ;
        _$Runtime$PresentOnce = new AtomicBoolean(false);
    }

    public List<Task<?>> tasks_$Runtime() {
        if (!created.compareAndSet(false, true) || PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = attachBaseContextTasks().iterator();
        while (it.hasNext()) {
            arrayList.add(new StageTaskWrapper((Task) it.next(), -100));
        }
        Iterator<T> it2 = attachBaseContextAfterTasks().iterator();
        while (it2.hasNext()) {
            arrayList.add(new StageTaskWrapper((Task) it2.next(), -80));
        }
        Iterator<T> it3 = onCreateBeforeTasks().iterator();
        while (it3.hasNext()) {
            arrayList.add(new StageTaskWrapper((Task) it3.next(), -60));
        }
        Iterator<T> it4 = onCreateTasks().iterator();
        while (it4.hasNext()) {
            arrayList.add(new StageTaskWrapper((Task) it4.next(), -40));
        }
        Iterator<T> it5 = onCreateAfterTasks().iterator();
        while (it5.hasNext()) {
            arrayList.add(new StageTaskWrapper((Task) it5.next(), -20));
        }
        Iterator<T> it6 = onCreateEndTasks().iterator();
        while (it6.hasNext()) {
            arrayList.add(new StageTaskWrapper((Task) it6.next(), -10));
        }
        return arrayList;
    }
}
