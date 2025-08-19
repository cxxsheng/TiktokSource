package com.ss.android.ugc.aweme.usercenter.internal.debug;

import X.AbstractC380560EpH;
import X.C2283308qK;
import X.C382370EsC;
import X.C530710Kks;
import Y.AComparatorS62S0000000_8;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.usercenter.internal.debug.UCDebugViewModel;
import com.ss.android.ugc.aweme.usercenter.internal.debug.UCDebugViewModel$search$1;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class UserCenterTableDataFragment extends Fragment implements SceneInterface {
    public RecyclerView d;
    public C382370EsC e;
    public UCTable c = UCTable.FRIEND;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 406));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 405));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 404));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/usercenter/internal/debug/UserCenterTableDataFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UserCenterTableDataFragment";
    }

    public final UCDebugViewModel uV() {
        return (UCDebugViewModel) this.f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.ss.android.ugc.aweme.usercenter.internal.debug.TableRowView] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ?? EmptyList;
        RecyclerView recyclerView;
        NextLiveData<List<AbstractC380560EpH>> nextLiveData;
        NextLiveData<List<AbstractC380560EpH>> nextLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        UCDebugViewModel uCDebugViewModelUV = uV();
        if (uCDebugViewModelUV != null) {
            UCTable uCTable = this.c;
            Intrinsics.checkNotNullParameter(uCTable, "<set-?>");
            uCDebugViewModelUV.c = uCTable;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xrv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS892S0100000_8(this, 395));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2g1_res_0x7f0ab922);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS892S0100000_8(this, 396));
        TextView textView = (TextView) this.h.getValue();
        if (textView != null) {
            textView.addTextChangedListener(new TextWatcher() { // from class: X.0EnS
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String string;
                    if (editable == null || (string = editable.toString()) == null) {
                        string = "";
                    }
                    UCDebugViewModel uCDebugViewModelUV2 = this.a.uV();
                    if (uCDebugViewModelUV2 != null) {
                        Job job = uCDebugViewModelUV2.d;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        uCDebugViewModelUV2.d = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new UCDebugViewModel$search$1(uCDebugViewModelUV2, string, null), 2, null);
                    }
                }
            });
        }
        this.c = this.c;
        if (uV() != null) {
            Class<AbstractC380560EpH> clazz = this.c.getDelegate().LIZJ().LIZJ();
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            ArrayList arrayList = new ArrayList();
            Iterator it = C530710Kks.LIZ(clazz).iterator();
            while (it.hasNext()) {
                EntityColumn entityColumn = (EntityColumn) ((Field) it.next()).getAnnotation(EntityColumn.class);
                if (entityColumn != null) {
                    arrayList.add(entityColumn);
                    if (entityColumn.isEncrypted()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(entityColumn.name());
                        sb.append('*');
                        final String strRelease = StringBuilderCache.release(sb);
                        final boolean z = false;
                        final int i = 10;
                        arrayList.add(new EntityColumn(strRelease, i, z) { // from class: com.ss.android.ugc.aweme.usercenter.internal.debug.UCDebugViewModel$annotationImpl$com_ss_android_ugc_aweme_usercenter_internal_debug_EntityColumn$0
                            public final /* synthetic */ int index;
                            public final /* synthetic */ boolean isEncrypted;
                            public final /* synthetic */ String name;

                            {
                                Intrinsics.checkNotNullParameter(strRelease, "name");
                                this.name = strRelease;
                                this.index = i;
                                this.isEncrypted = z;
                            }

                            @Override // java.lang.annotation.Annotation
                            public final /* synthetic */ Class annotationType() {
                                return EntityColumn.class;
                            }

                            @Override // java.lang.annotation.Annotation
                            public final boolean equals(Object obj) {
                                if (!(obj instanceof EntityColumn)) {
                                    return false;
                                }
                                EntityColumn entityColumn2 = (EntityColumn) obj;
                                return Intrinsics.areEqual(name(), entityColumn2.name()) && index() == entityColumn2.index() && isEncrypted() == entityColumn2.isEncrypted();
                            }

                            @Override // java.lang.annotation.Annotation
                            public final int hashCode() {
                                return (this.name.hashCode() ^ 428460789) + ((-140951506) ^ this.index) + ((this.isEncrypted ? 1231 : 1237) ^ (-1873780410));
                            }

                            @Override // com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn
                            public final /* synthetic */ int index() {
                                return this.index;
                            }

                            @Override // com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn
                            public final /* synthetic */ boolean isEncrypted() {
                                return this.isEncrypted;
                            }

                            @Override // com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn
                            public final /* synthetic */ String name() {
                                return this.name;
                            }

                            @Override // java.lang.annotation.Annotation
                            public final String toString() {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("@com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn(name=");
                                sb2.append(this.name);
                                sb2.append(", index=");
                                sb2.append(this.index);
                                sb2.append(", isEncrypted=");
                                sb2.append(this.isEncrypted);
                                sb2.append(')');
                                return StringBuilderCache.release(sb2);
                            }
                        });
                    }
                }
            }
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS62S0000000_8(29));
            }
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                EmptyList.add(((EntityColumn) it2.next()).name());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ?? r0 = (TableRowView) this.g.getValue();
        if (r0 != 0) {
            r0.LIZ(EmptyList);
        }
        TableRowView tableRowView = (TableRowView) this.g.getValue();
        if (tableRowView != null) {
            Iterator it3 = ((ArrayList) tableRowView.a).iterator();
            int i2 = 0;
            while (it3.hasNext()) {
                Object next = it3.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) next;
                TextView textView2 = (TextView) CollectionsKt___CollectionsKt.getOrNull(tableRowView.b, i2);
                if (textView2 != null) {
                    textView2.setText(str);
                }
                i2 = i3;
            }
        }
        View view2 = getView();
        if (view2 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.recycler_view);
        } else {
            recyclerView = null;
        }
        this.d = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new DividerItemDecoration(requireContext(), 1));
        }
        C382370EsC c382370EsC = new C382370EsC(EmptyList);
        this.e = c382370EsC;
        c382370EsC.c = new ALambdaS945S0100000_8(this, 80);
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.e);
        }
        UCDebugViewModel uCDebugViewModelUV2 = uV();
        if (uCDebugViewModelUV2 != null && (nextLiveData2 = uCDebugViewModelUV2.a) != null) {
            nextLiveData2.observe(this, new C2283308qK(new ALambdaS892S0100000_8(this, 394)));
        }
        UCDebugViewModel uCDebugViewModelUV3 = uV();
        if (uCDebugViewModelUV3 != null && (nextLiveData = uCDebugViewModelUV3.b) != null) {
            nextLiveData.observe(this, new C2283308qK(new ALambdaS888S0100000_4(this, 789)));
        }
        UCDebugViewModel uCDebugViewModelUV4 = uV();
        if (uCDebugViewModelUV4 == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UCDebugViewModel$reload$1(uCDebugViewModelUV4, null), 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2cb2, viewGroup, false);
    }
}
