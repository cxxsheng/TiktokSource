package com.ss.android.ugc.aweme.commercialize.anchor;

import X.AnonymousClass1076;
import X.AnonymousClass1077;
import X.AnonymousClass1078;
import X.AnonymousClass1079;
import X.C106I;
import X.C106W;
import X.InterfaceC19264010Hz;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.AnchorMainServiceImpl;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AnchorAdapterServiceImpl implements IAnchorAdapterService {
    public static volatile AnchorAdapterServiceImpl LIZ;

    public static AnchorAdapterServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (AnchorAdapterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AnchorAdapterServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAnchorAdapterService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAnchorAdapterService.class, false);
        if (serviceFromMap != null) {
            return (IAnchorAdapterService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorAdapterService
    public final InterfaceC19264010Hz LIZ(AnchorBusinessType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (AnonymousClass1078.LIZ[type.ordinal()] == 2) {
            return new InterfaceC19264010Hz() { // from class: X.1071
                @Override // X.InterfaceC19264010Hz
                public final void LIZ() {
                }

                @Override // X.InterfaceC19264010Hz
                public final void LIZIZ() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
                    eventMapBuilderNewBuilder.appendParam("target_app_id", "2210");
                    eventMapBuilderNewBuilder.appendParam("position", "search_result");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("gc_label_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.anchor.mob.GameAnchorMob", "com.ss.android.ugc.aweme.anchor.mob.GameAnchorMob", "onSearchFragmentRefresh", "(Ljava/util/List;Z)V", "0");
                }

                @Override // X.InterfaceC19264010Hz
                public final void LIZJ() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
                    eventMapBuilderNewBuilder.appendParam("target_app_id", "2210");
                    eventMapBuilderNewBuilder.appendParam("position", "enter_page");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("gc_label_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.anchor.mob.GameAnchorMob", "com.ss.android.ugc.aweme.anchor.mob.GameAnchorMob", "onSelectionFragmentRefresh", "(Ljava/util/List;Z)V", "0");
                }
            };
        }
        return new InterfaceC19264010Hz() { // from class: X.1075
            @Override // X.InterfaceC19264010Hz
            public final void LIZ() {
            }

            @Override // X.InterfaceC19264010Hz
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC19264010Hz
            public final void LIZJ() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorAdapterService
    public final AnonymousClass1079 LIZJ(AnchorBusinessType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = AnonymousClass1078.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return new AnonymousClass1076();
                        }
                        return new AnonymousClass1077();
                    }
                    return new AnonymousClass1077() { // from class: X.1073
                        @Override // X.AnonymousClass1079, X.InterfaceC19262810Hn
                        public final int title() {
                            return 0;
                        }
                    };
                }
                return new AnonymousClass1076() { // from class: X.1074
                    @Override // X.AnonymousClass1079, X.InterfaceC19262810Hn
                    public final int LIZ() {
                        return R.string.__res_0x7f1116eb;
                    }

                    @Override // X.AnonymousClass1076, X.InterfaceC19262810Hn
                    public final int LIZIZ() {
                        return R.layout.__res_0x7f0d4467;
                    }

                    @Override // X.AnonymousClass1079, X.InterfaceC19262810Hn
                    public final int title() {
                        return R.string.__res_0x7f1116ff;
                    }
                };
            }
            return new AnonymousClass1076() { // from class: X.1072
                @Override // X.AnonymousClass1079, X.InterfaceC19262810Hn
                public final int LIZ() {
                    return R.string.__res_0x7f1116ea;
                }

                @Override // X.AnonymousClass1079, X.InterfaceC19262810Hn
                public final int title() {
                    return R.string.__res_0x7f1116fd;
                }
            };
        }
        return new AnonymousClass1076() { // from class: X.1074
            @Override // X.AnonymousClass1079, X.InterfaceC19262810Hn
            public final int LIZ() {
                return R.string.__res_0x7f1116eb;
            }

            @Override // X.AnonymousClass1076, X.InterfaceC19262810Hn
            public final int LIZIZ() {
                return R.layout.__res_0x7f0d4467;
            }

            @Override // X.AnonymousClass1079, X.InterfaceC19262810Hn
            public final int title() {
                return R.string.__res_0x7f1116ff;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorAdapterService
    public final C106I LIZIZ(AnchorBusinessType type, final C106W c106w) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = AnonymousClass1078.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return new C106I(c106w) { // from class: X.106S
                                @Override // X.C106I
                                public final void LIZIZ(C849740XEz adapter, C106W c106w2, String fragmentType) {
                                    Intrinsics.checkNotNullParameter(adapter, "adapter");
                                    Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
                                    adapter.LLLLJI(AnchorCell.class, new C106T<AnchorCell, RecyclerView.ViewHolder>(c106w2) { // from class: X.1063
                                        @Override // X.C0XF0
                                        public final void LIZIZ(RecyclerView.ViewHolder holder, Object cell) {
                                            Intrinsics.checkNotNullParameter(holder, "holder");
                                            Intrinsics.checkNotNullParameter(cell, "cell");
                                        }

                                        @Override // X.C0XF0
                                        public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                                            Intrinsics.checkNotNullParameter(inflater, "inflater");
                                            Intrinsics.checkNotNullParameter(parent, "parent");
                                            final View view = new View(parent.getContext());
                                            return new RecyclerView.ViewHolder(view) { // from class: X.1064
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(view);
                                                    Intrinsics.checkNotNullParameter(view, "itemView");
                                                }
                                            };
                                        }
                                    });
                                }
                            };
                        }
                        return new C106I(c106w) { // from class: X.106R
                            @Override // X.C106I
                            public final void LIZIZ(C849740XEz adapter, C106W c106w2, String fragmentType) {
                                Intrinsics.checkNotNullParameter(adapter, "adapter");
                                Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
                                adapter.LLLLJI(AnchorCell.class, AnchorMainServiceImpl.LJFF().LIZIZ(c106w2, fragmentType));
                            }
                        };
                    }
                    return new C106I(c106w) { // from class: X.106R
                        @Override // X.C106I
                        public final void LIZIZ(C849740XEz adapter, C106W c106w2, String fragmentType) {
                            Intrinsics.checkNotNullParameter(adapter, "adapter");
                            Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
                            adapter.LLLLJI(AnchorCell.class, AnchorMainServiceImpl.LJFF().LIZIZ(c106w2, fragmentType));
                        }
                    };
                }
                return new C106I(c106w) { // from class: X.106Q
                    @Override // X.C106I
                    public final void LIZIZ(C849740XEz adapter, C106W c106w2, String fragmentType) {
                        Intrinsics.checkNotNullParameter(adapter, "adapter");
                        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
                        adapter.LLLLJI(AnchorCell.class, AnchorMainServiceImpl.LJFF().LIZLLL(c106w2, fragmentType));
                    }
                };
            }
            return new C106I(c106w) { // from class: X.106P
                @Override // X.C106I
                public final void LIZIZ(C849740XEz adapter, C106W c106w2, String fragmentType) {
                    Intrinsics.checkNotNullParameter(adapter, "adapter");
                    Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
                    adapter.LLLLJI(AnchorCell.class, AnchorMainServiceImpl.LJFF().LJ(c106w2, fragmentType));
                }
            };
        }
        return new C106I(c106w) { // from class: X.106Q
            @Override // X.C106I
            public final void LIZIZ(C849740XEz adapter, C106W c106w2, String fragmentType) {
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
                adapter.LLLLJI(AnchorCell.class, AnchorMainServiceImpl.LJFF().LIZLLL(c106w2, fragmentType));
            }
        };
    }
}
