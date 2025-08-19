package com.ss.android.ugc.aweme.feed.adapter.load;

import X.C20345614cV;
import X.InterfaceC20344614cL;
import X.InterfaceC20346214cb;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.article.common.monitor.stack.Stack;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.load.ItemViewLoader;
import com.ss.android.ugc.aweme.feed.adapter.load.QuickViewLoader;
import com.ss.android.ugc.aweme.feed.viewholder.preload.LivePreviewWidgetPreloadHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.preload.TriggerType;
import com.ss.android.ugc.aweme.preload.ILoaderType;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class LoadFactoryEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadFactoryEnum[] $VALUES;
    public static final C20345614cV Companion;
    public static final LoadFactoryEnum ITEM_VIEW;
    public static final LoadFactoryEnum LIVE_WIDGET;
    public static final LoadFactoryEnum ONLY_VIEW;
    public static final LoadFactoryEnum QUICK;
    public static final LoadFactoryEnum VIEW_AND_HOLDER;
    public static final Lazy<SparseArray<LoadFactoryEnum>> factoryArray$delegate;
    public final InterfaceC20346214cb<InterfaceC20344614cL> factory;
    public final int key;

    public static EnumEntries<LoadFactoryEnum> getEntries() {
        return $ENTRIES;
    }

    public final InterfaceC20346214cb<InterfaceC20344614cL> getFactory() {
        return this.factory;
    }

    public final int getKey() {
        return this.key;
    }

    public static LoadFactoryEnum[] values() {
        return (LoadFactoryEnum[]) $VALUES.clone();
    }

    static {
        LoadFactoryEnum loadFactoryEnum = new LoadFactoryEnum("VIEW_AND_HOLDER", 0, 0, new InterfaceC20346214cb<InterfaceC20344614cL>() { // from class: X.14cP
            @Override // X.InterfaceC20346214cb
            public final List<InterfaceC20345914cY<InterfaceC20344614cL>> LIZ(int i) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(new ItemViewLoader(i));
                if (i == 2) {
                    linkedList.add(new C20344814cN(i));
                    return linkedList;
                }
                linkedList.add(new AbstractC20345214cR(i) { // from class: X.14cM
                    @Override // X.AbstractC20345214cR, X.InterfaceC20345914cY
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // X.AbstractC20345214cR, X.InterfaceC20345914cY
                    public final ILoaderType LIZLLL() {
                        return ILoaderType.VIEW_HOLDER;
                    }

                    @Override // X.InterfaceC20345914cY
                    public final void LIZ(C20345814cX chain, InterfaceC20346414cd interfaceC20346414cd) {
                        InterfaceC20344614cL context = (InterfaceC20344614cL) interfaceC20346414cd;
                        Intrinsics.checkNotNullParameter(chain, "chain");
                        Intrinsics.checkNotNullParameter(context, "context");
                        View viewLIZJ = context.LIZJ(this.LIZ);
                        if (viewLIZJ == null) {
                            chain.LIZ(context);
                            return;
                        }
                        try {
                            if (!context.LJ(this.LIZ, viewLIZJ)) {
                                return;
                            }
                            context.LIZ(this.LIZ, viewLIZJ);
                            chain.LIZ(context);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ada.loa6.vie41", "lo", "java/lang/Throwable", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(6, "ViewHolderLoader", Stack.getExceptionStack(th));
                        }
                    }
                });
                return linkedList;
            }
        });
        VIEW_AND_HOLDER = loadFactoryEnum;
        LoadFactoryEnum loadFactoryEnum2 = new LoadFactoryEnum("ONLY_VIEW", 1, 1, new InterfaceC20346214cb<InterfaceC20344614cL>() { // from class: X.14cQ
            @Override // X.InterfaceC20346214cb
            public final List<InterfaceC20345914cY<InterfaceC20344614cL>> LIZ(int i) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(new ItemViewLoader(i));
                return linkedList;
            }
        });
        ONLY_VIEW = loadFactoryEnum2;
        LoadFactoryEnum loadFactoryEnum3 = new LoadFactoryEnum("QUICK", 2, 2, new InterfaceC20346214cb<InterfaceC20344614cL>() { // from class: X.14cU
            @Override // X.InterfaceC20346214cb
            public final List<InterfaceC20345914cY<InterfaceC20344614cL>> LIZ(int i) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(new QuickViewLoader(i));
                return linkedList;
            }
        });
        QUICK = loadFactoryEnum3;
        LoadFactoryEnum loadFactoryEnum4 = new LoadFactoryEnum("ITEM_VIEW", 3, 3, new InterfaceC20346214cb<InterfaceC20344614cL>() { // from class: X.14cS
            public final List<InterfaceC20345914cY<InterfaceC20344614cL>> LIZIZ() {
                LinkedList linkedList = new LinkedList();
                linkedList.add(new AbstractC20345214cR() { // from class: X.0aIv
                    @Override // X.InterfaceC20345914cY
                    public final void LIZ(C20345814cX chain, InterfaceC20346414cd context) {
                        Intrinsics.checkNotNullParameter(chain, "chain");
                        Intrinsics.checkNotNullParameter(context, "context");
                        chain.LIZ(context);
                    }
                });
                return linkedList;
            }

            @Override // X.InterfaceC20346214cb
            public final List<InterfaceC20345914cY<InterfaceC20344614cL>> LIZ(int i) {
                return LIZIZ();
            }
        });
        ITEM_VIEW = loadFactoryEnum4;
        LoadFactoryEnum loadFactoryEnum5 = new LoadFactoryEnum("LIVE_WIDGET", 4, 4, new InterfaceC20346214cb<InterfaceC20344614cL>() { // from class: X.14cT
            public final List<InterfaceC20345914cY<InterfaceC20344614cL>> LIZIZ() {
                LinkedList linkedList = new LinkedList();
                linkedList.add(new AbstractC20345214cR() { // from class: X.0aHj
                    @Override // X.AbstractC20345214cR, X.InterfaceC20345914cY
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // X.InterfaceC20345914cY
                    public final void LIZ(C20345814cX chain, InterfaceC20346414cd context) {
                        Intrinsics.checkNotNullParameter(chain, "chain");
                        Intrinsics.checkNotNullParameter(context, "context");
                        LiveOuterService.LLLLLLIL().LJJJJIZL();
                        TriggerType triggerType = TriggerType.PRELOAD_FACTORY;
                        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
                        LivePreviewWidgetPreloadHelper.LIZ.getClass();
                        LivePreviewWidgetPreloadHelper.LIZJ(triggerType, 0);
                        chain.LIZ(context);
                    }
                });
                return linkedList;
            }

            @Override // X.InterfaceC20346214cb
            public final List<InterfaceC20345914cY<InterfaceC20344614cL>> LIZ(int i) {
                return LIZIZ();
            }
        });
        LIVE_WIDGET = loadFactoryEnum5;
        LoadFactoryEnum[] loadFactoryEnumArr = {loadFactoryEnum, loadFactoryEnum2, loadFactoryEnum3, loadFactoryEnum4, loadFactoryEnum5};
        $VALUES = loadFactoryEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadFactoryEnumArr);
        Companion = new C20345614cV();
        factoryArray$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(266));
    }

    public static LoadFactoryEnum valueOf(String str) {
        return (LoadFactoryEnum) Enum.valueOf(LoadFactoryEnum.class, str);
    }

    public LoadFactoryEnum(String str, int i, int i2, InterfaceC20346214cb interfaceC20346214cb) {
        this.key = i2;
        this.factory = interfaceC20346214cb;
    }
}
