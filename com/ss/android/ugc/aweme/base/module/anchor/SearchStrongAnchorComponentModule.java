package com.ss.android.ugc.aweme.base.module.anchor;

import X.C0Y1Z;
import X.C0Y28;
import X.C1219990hkA;
import X.C1230304ks;
import X.C2227308hI;
import X.C865220Xq9;
import X.InterfaceC862490Xlk;
import X.InterfaceC865230XqA;
import Y.ACListenerS22S0300000_21;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.module.ISearchComponentCustomFactory;
import com.ss.android.ugc.aweme.base.module.SearchBaseCustomModule;
import com.ss.android.ugc.aweme.base.module.anchor.SearchStrongAnchorComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.SearchComponentType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchStrongAnchorComponentModule extends QUIModule {
    public final ViewGroup a;
    public final boolean b;
    public final Map<String, Integer> c;

    public SearchStrongAnchorComponentModule() {
        this(null, false, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchStrongAnchorComponentModule";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ContainerType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ContainerType[] $VALUES;
        public static final ContainerType SINGLE;
        public final String value = "single";

        public static EnumEntries<ContainerType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ContainerType[] values() {
            return (ContainerType[]) $VALUES.clone();
        }

        static {
            ContainerType containerType = new ContainerType();
            SINGLE = containerType;
            ContainerType[] containerTypeArr = {containerType};
            $VALUES = containerTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(containerTypeArr);
        }

        public static ContainerType valueOf(String str) {
            return (ContainerType) Enum.valueOf(ContainerType.class, str);
        }
    }

    public static final class SearchStrongAnchorComponentPresenter extends QPresenter {
        public final boolean a;
        public C865220Xq9<?> b;
        public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 24));
        public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 25));
        public final AObjectS159S0100000_21 e = new AObjectS159S0100000_21(this, 5);

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        public final void onUnBind() {
            super.onUnBind();
            this.b = null;
        }

        public SearchStrongAnchorComponentPresenter(boolean z) {
            this.a = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        public final void onBind(QModel qModel) {
            C0Y1Z<?> c0y1zLIZ;
            C865220Xq9<?> c865220Xq9;
            NormalAnchorInfo doubleColumnNormalAnchorInfo;
            QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
            InterfaceC865230XqA<C0Y1Z<?>> interfaceC865230XqA;
            InterfaceC865230XqA<C0Y1Z<?>> interfaceC865230XqA2;
            QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData2;
            InterfaceC865230XqA<C0Y1Z<?>> interfaceC865230XqA3;
            C1230304ks c1230304ks;
            String str;
            C1230304ks c1230304ks2;
            String str2;
            String str3;
            UrlModel urlModel;
            Integer num;
            UrlModel urlModel2;
            Aweme aweme;
            SearchExtraStruct searchExtraStruct;
            InterfaceC862490Xlk interfaceC862490Xlk;
            String str4 = null;
            if ((qModel instanceof InterfaceC862490Xlk) && (interfaceC862490Xlk = (InterfaceC862490Xlk) qModel) != null) {
                c0y1zLIZ = interfaceC862490Xlk.LIZ();
            } else {
                c0y1zLIZ = null;
            }
            if ((c0y1zLIZ instanceof C865220Xq9) && (c865220Xq9 = (C865220Xq9) c0y1zLIZ) != null) {
                this.b = c865220Xq9;
                Data data = c865220Xq9.LIZJ;
                if ((data instanceof Aweme) && (aweme = (Aweme) data) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null) {
                    doubleColumnNormalAnchorInfo = searchExtraStruct.getDoubleColumnNormalAnchorInfo();
                } else {
                    doubleColumnNormalAnchorInfo = null;
                }
                SmartImageView smartImageView = (SmartImageView) getQuery().find(R.id.ame).viewNullable();
                if (smartImageView != null) {
                    C865220Xq9<?> c865220Xq92 = this.b;
                    if (c865220Xq92 != null) {
                        urlModel = c865220Xq92.LIZ;
                    } else {
                        urlModel = null;
                    }
                    if (urlModel != null) {
                        if (c865220Xq92 != null) {
                            urlModel2 = c865220Xq92.LIZ;
                        } else {
                            urlModel2 = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel2));
                        lightenImageRequestBuilderLoad.callerId("StrongAnchorComponent");
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                    } else if (c865220Xq92 != null && c865220Xq92.LIZIZ != null) {
                        if (c865220Xq92 != null) {
                            num = c865220Xq92.LIZIZ;
                        } else {
                            num = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(num);
                        lightenImageRequestBuilderLoad2.callerId("StrongAnchorComponent");
                        lightenImageRequestBuilderLoad2.into(smartImageView);
                        lightenImageRequestBuilderLoad2.display();
                    }
                }
                TextView textView = (TextView) getQuery().find(R.id.al2).viewNullable();
                if (textView != null) {
                    C865220Xq9<?> c865220Xq93 = this.b;
                    if (c865220Xq93 != null && (c1230304ks2 = c865220Xq93.LIZLLL) != null && (str2 = c1230304ks2.LIZ) != null && str2.length() != 0) {
                        if (c1230304ks2 != null) {
                            str3 = c1230304ks2.LIZ;
                        } else {
                            str3 = null;
                        }
                        textView.setText(str3);
                        textView.setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(c1230304ks2, 1475));
                    } else {
                        textView.setVisibility(8);
                    }
                }
                TextView textView2 = (TextView) getQuery().find(R.id.al3).viewNullable();
                if (textView2 != null) {
                    C865220Xq9<?> c865220Xq94 = this.b;
                    if (c865220Xq94 != null && (c1230304ks = c865220Xq94.LJ) != null && (str = c1230304ks.LIZ) != null && str.length() != 0) {
                        if (c1230304ks != null) {
                            str4 = c1230304ks.LIZ;
                        }
                        textView2.setText(str4);
                        textView2.setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(c1230304ks, 1476));
                    } else {
                        textView2.setVisibility(8);
                    }
                }
                C865220Xq9<?> c865220Xq95 = this.b;
                if (c865220Xq95 != null && (interfaceC865230XqA3 = c865220Xq95.LJFF) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS22S0300000_21(interfaceC865230XqA3, this, doubleColumnNormalAnchorInfo, 1));
                }
                if (C1219990hkA.LIZ) {
                    CardLifeCycle cardLifeCycle = (CardLifeCycle) this.c.getValue();
                    if (cardLifeCycle != null && (qArchLiveData2 = cardLifeCycle.a) != null) {
                        qArchLiveData2.observe(getQContext().lifecycleOwner(), this.e, true);
                    }
                } else {
                    CardLifeCycle cardLifeCycle2 = (CardLifeCycle) this.c.getValue();
                    if (cardLifeCycle2 != null && (qArchLiveData = cardLifeCycle2.a) != null) {
                        qArchLiveData.observe(getQContext().lifecycleOwner(), this.e);
                    }
                }
                final View view = getView();
                if (ViewCompat.isAttachedToWindow(view)) {
                    C865220Xq9<?> c865220Xq96 = this.b;
                    if (c865220Xq96 != null && (interfaceC865230XqA2 = c865220Xq96.LJFF) != null) {
                        interfaceC865230XqA2.LJFF(getView(), c865220Xq96);
                    }
                } else {
                    view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xq4
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view2) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view2) {
                            InterfaceC865230XqA<C0Y1Z<?>> interfaceC865230XqA4;
                            view.removeOnAttachStateChangeListener(this);
                            SearchStrongAnchorComponentModule.SearchStrongAnchorComponentPresenter searchStrongAnchorComponentPresenter = this;
                            C865220Xq9<?> c865220Xq97 = searchStrongAnchorComponentPresenter.b;
                            if (c865220Xq97 != null && (interfaceC865230XqA4 = c865220Xq97.LJFF) != null) {
                                interfaceC865230XqA4.LJFF(searchStrongAnchorComponentPresenter.getView(), c865220Xq97);
                            }
                        }
                    });
                }
                final View view2 = getView();
                if (!ViewCompat.isAttachedToWindow(view2)) {
                    C865220Xq9<?> c865220Xq97 = this.b;
                    if (c865220Xq97 != null && (interfaceC865230XqA = c865220Xq97.LJFF) != null) {
                        interfaceC865230XqA.LIZJ(getView(), c865220Xq97);
                    }
                } else {
                    view2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xq5
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view3) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view3) {
                            InterfaceC865230XqA<C0Y1Z<?>> interfaceC865230XqA4;
                            view2.removeOnAttachStateChangeListener(this);
                            SearchStrongAnchorComponentModule.SearchStrongAnchorComponentPresenter searchStrongAnchorComponentPresenter = this;
                            C865220Xq9<?> c865220Xq98 = searchStrongAnchorComponentPresenter.b;
                            if (c865220Xq98 != null && (interfaceC865230XqA4 = c865220Xq98.LJFF) != null) {
                                interfaceC865230XqA4.LIZJ(searchStrongAnchorComponentPresenter.getView(), c865220Xq98);
                            }
                        }
                    });
                }
                View view3 = getView();
                Context context = getQContext().context();
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(context, "context");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchStrongAnchorComponentPresenter(this.b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        SearchBaseCustomModule searchBaseCustomModuleLIZ;
        C0Y28 c0y28 = ISearchComponentCustomFactory.LIZ;
        SearchComponentType componentType = SearchComponentType.STRONG_ANCHOR;
        Map<String, Integer> parentMap = this.c;
        c0y28.getClass();
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(parentMap, "parentMap");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_base_module_ISearchComponentCustomFactory = MonsterSingleTon.com_ss_android_ugc_aweme_base_module_ISearchComponentCustomFactory(true);
        ArrayList arrayList = null;
        if (setCom_ss_android_ugc_aweme_base_module_ISearchComponentCustomFactory != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : setCom_ss_android_ugc_aweme_base_module_ISearchComponentCustomFactory) {
                ISearchComponentCustomFactory iSearchComponentCustomFactory = (ISearchComponentCustomFactory) obj;
                if (iSearchComponentCustomFactory.getProtocol().getComponentType() == componentType && parentMap.containsKey(iSearchComponentCustomFactory.getProtocol().getContainerType())) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ISearchComponentCustomFactory iSearchComponentCustomFactory2 = (ISearchComponentCustomFactory) it.next();
                Integer num = parentMap.get(iSearchComponentCustomFactory2.getProtocol().getContainerType());
                if (num != null && (searchBaseCustomModuleLIZ = iSearchComponentCustomFactory2.LIZ(num.intValue())) != null) {
                    arrayList.add(searchBaseCustomModuleLIZ);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        InterfaceC862490Xlk interfaceC862490Xlk;
        C0Y1Z<?> c0y1zLIZ;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        if (qModel instanceof InterfaceC862490Xlk) {
            interfaceC862490Xlk = (InterfaceC862490Xlk) qModel;
        } else {
            interfaceC862490Xlk = null;
        }
        if (interfaceC862490Xlk != null && (c0y1zLIZ = interfaceC862490Xlk.LIZ()) != null && (c0y1zLIZ instanceof C865220Xq9)) {
            if (this.b) {
                C865220Xq9 c865220Xq9 = (C865220Xq9) c0y1zLIZ;
                c865220Xq9.LJI = true;
                Data data = c865220Xq9.LIZJ;
                if ((data instanceof Aweme) && (aweme = (Aweme) data) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.getDoubleColumnNormalAnchorInfo() != null) {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = true;
        if (this.b) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                z = false;
            } else {
                viewGroup = viewGroup2;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2f86, viewGroup, z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
        ViewGroup viewGroup3 = this.a;
        if (viewGroup3 == null) {
            z = false;
        } else {
            viewGroup = viewGroup3;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, R.layout.__res_0x7f0d2f87, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchStrongAnchorComponentModule(ViewGroup viewGroup, boolean z, int i) {
        super(-1, null);
        viewGroup = (i & 1) != 0 ? null : viewGroup;
        z = (i & 2) != 0 ? false : z;
        this.a = viewGroup;
        this.b = z;
        this.c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(ContainerType.SINGLE.getValue(), Integer.valueOf(R.id.al6)));
    }
}
