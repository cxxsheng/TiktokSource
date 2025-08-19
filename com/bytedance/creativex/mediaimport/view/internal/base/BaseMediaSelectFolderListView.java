package com.bytedance.creativex.mediaimport.view.internal.base;

import X.AbstractC1359480lN9;
import X.C0M9E;
import X.C1360730lPA;
import X.C703340Rbd;
import X.InterfaceC21119517e2;
import X.InterfaceC567940M9d;
import X.InterfaceC568000M9j;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectFolderListView;
import com.bytedance.creativex.mediaimport.view.internal.folder.FolderItemViewHolder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class BaseMediaSelectFolderListView<DATA> extends BaseMediaCoreListView<DATA> {
    public final InterfaceC567940M9d<DATA> LJIIJ;
    public final boolean LJIIJJI;
    public final C1360730lPA LJIIL;
    public final Function2<DATA, Integer, Unit> LJIILIIL;
    public final PublishSubject LJIILJJIL;

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final DiffUtil.Callback LJIIL(List<? extends DATA> oldList, List<? extends DATA> newList) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        return null;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final AbstractC1359480lN9<DATA> LJIIJJI() {
        return new AbstractC1359480lN9<DATA>() { // from class: X.0lP7
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.b.LJIJ(holder, i, false);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                BaseMediaSelectFolderListView<DATA> baseMediaSelectFolderListView = this.b;
                final Function2<DATA, Integer, Unit> folderClickListener = baseMediaSelectFolderListView.LJIILIIL;
                baseMediaSelectFolderListView.getClass();
                Intrinsics.checkNotNullParameter(folderClickListener, "folderClickListener");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3759, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new FolderItemViewHolder<SimpleDraweeView>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, folderClickListener) { // from class: X.0lP8
                    @Override // com.bytedance.creativex.mediaimport.view.internal.folder.FolderItemViewHolder
                    public final SimpleDraweeView i2() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.m20);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        return (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // com.bytedance.creativex.mediaimport.view.internal.folder.FolderItemViewHolder
                    public final void h2(InterfaceC568000M9j newItem) {
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        Uri uri = newItem.getUri();
                        int i2 = this.itemView.getLayoutParams().width;
                        if (i2 <= 0) {
                            i2 = -1;
                        }
                        AVFrescoHelper.bindImage((SimpleDraweeView) this.c.getValue(), uri, i2, i2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, folderClickListener);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        Intrinsics.checkNotNullParameter(folderClickListener, "folderClickListener");
                    }
                };
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                this.b.LJIJ(holder, i, !payloads.isEmpty());
            }
        };
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final void LJII() {
        super.LJII();
        if (this.LJIIL.LIZ != 0) {
            LJ().setBackgroundResource(this.LJIIL.LIZ);
        }
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final RecyclerView.LayoutManager LJIILIIL(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        return new LinearLayoutManager(this.LIZ, 1, false);
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final View LJIIJ(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d375a, viewGroup, this.LJIIJJI);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final InterfaceC21119517e2<CommonUiState> LJIILLIIL(View content) {
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC21119517e2<CommonUiState> interfaceC21119517e2LJIILLIIL = super.LJIILLIIL(content);
        ((C703340Rbd) interfaceC21119517e2LJIILLIIL).LIZ(CommonUiState.EMPTY, new ALambdaS913S0100000_29((BaseMediaSelectFolderListView) this, 34));
        return interfaceC21119517e2LJIILLIIL;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [DATA, com.bytedance.creativex.mediaimport.repository.api.IFolderItem, java.lang.Object] */
    public final void LJIJ(RecyclerView.ViewHolder holder, int i, boolean z) {
        FolderItemViewHolder folderItemViewHolder;
        String path;
        InterfaceC568000M9j interfaceC568000M9jLIZ;
        ?? data = (DATA) ((IFolderItem) LJFF().LJFF(i));
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        String path2 = null;
        if ((holder instanceof FolderItemViewHolder) && (folderItemViewHolder = (FolderItemViewHolder) holder) != null) {
            folderItemViewHolder.d.setText(data.getName());
            folderItemViewHolder.e.setText(String.valueOf(data.getSize()));
            if (!z) {
                IFolderItem iFolderItem = (IFolderItem) folderItemViewHolder.b;
                if (iFolderItem != null && (interfaceC568000M9jLIZ = C0M9E.LIZ(iFolderItem)) != null) {
                    path = interfaceC568000M9jLIZ.getPath();
                } else {
                    path = null;
                }
                InterfaceC568000M9j interfaceC568000M9jLIZ2 = C0M9E.LIZ(data);
                if (interfaceC568000M9jLIZ2 != null) {
                    path2 = interfaceC568000M9jLIZ2.getPath();
                }
                if (!Intrinsics.areEqual(path, path2) && interfaceC568000M9jLIZ2 != null && interfaceC568000M9jLIZ2.getPath().length() > 0) {
                    folderItemViewHolder.h2(interfaceC568000M9jLIZ2);
                }
            }
            folderItemViewHolder.b = data;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMediaSelectFolderListView(Context context, LifecycleOwner lifecycle, InterfaceC567940M9d interfaceC567940M9d, ViewGroup viewGroup, Function1 function1) {
        super(context, lifecycle, interfaceC567940M9d, viewGroup, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LJIIJ = interfaceC567940M9d;
        this.LJIIJJI = true;
        C1360730lPA c1360730lPA = new C1360730lPA(0);
        this.LJIIL = c1360730lPA;
        this.LJIILIIL = new ALambdaS966S0100000_29(this, (BaseMediaSelectFolderListView<Object>) 2);
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIILJJIL = publishSubjectCreate;
        if (function1 != null) {
            function1.invoke(c1360730lPA);
        }
    }
}
