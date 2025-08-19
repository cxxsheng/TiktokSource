package com.ss.android.ugc.aweme.socialnotice.quick.uimodule.filter;

import X.AbstractC2241501ChV;
import X.C1364990lW2;
import X.C15AW;
import X.C1677660teL;
import X.C2241141Cgv;
import X.C2241491ChU;
import X.C2241611Chg;
import X.C2241861Ci5;
import X.C512380JwP;
import X.InterfaceC2241581Chd;
import Y.AObjectS183S0100000_48;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.uimodule.filter.NoticePageTagFilterPresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.uimodule.filter.NoticePageTagFilterVM;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.TagScrollGroup;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes44.dex */
public final class NoticePageTagFilterPresenter extends BaseNoticePresenter<NoticePageTagFilterVM> {
    public int c;
    public C2241491ChU d;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final boolean U() {
        return true;
    }

    public NoticePageTagFilterPresenter() {
        super(NoticePageTagFilterVM.class);
        this.c = -1;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void V(C2241141Cgv nContext) {
        String qualifiedName;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        C2241611Chg c2241611ChgFl1 = T().fl1();
        if (c2241611ChgFl1 != null) {
            LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C1364990lW2.class);
            AObjectS183S0100000_48 aObjectS183S0100000_48 = new AObjectS183S0100000_48(this, 99);
            if (lifecycleOwner != null && (qualifiedName = orCreateKotlinClass.getQualifiedName()) != null) {
                ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = c2241611ChgFl1.Zk1();
                MutableLiveData<?> mutableLiveData = concurrentHashMapZk1.get(qualifiedName);
                if (mutableLiveData == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData = new MutableLiveData<>()))) != null) {
                    mutableLiveData = mutableLiveDataPutIfAbsent;
                }
                mutableLiveData.observe(lifecycleOwner, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_48, 445)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1ChU, X.1ChV] */
    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void W(final C2241141Cgv nContext) {
        int i;
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        C1677660teL.LIZ("TagFilter", "tag filter init");
        TagScrollGroup tagScrollGroup = (TagScrollGroup) getQuery().find(R.id.zwx).viewNullable();
        if (tagScrollGroup != 0) {
            tagScrollGroup.setCanReverseSelect(false);
            tagScrollGroup.setAutoScrollToCenter(true);
            final List listLIZIZ = C15AW.LIZIZ(true);
            C2241861Ci5 c2241861Ci5 = (C2241861Ci5) CollectionsKt___CollectionsKt.firstOrNull(listLIZIZ);
            if (c2241861Ci5 != null) {
                i = c2241861Ci5.LIZ;
            } else {
                i = -1;
            }
            this.c = i;
            ?? r0 = new AbstractC2241501ChV<C2241861Ci5>(listLIZIZ) { // from class: X.1ChU
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(listLIZIZ);
                    Intrinsics.checkNotNullParameter(listLIZIZ, "noticeSubTabList");
                }

                @Override // X.AbstractC2241501ChV
                public final View LIZ(TagScrollGroup parent, Object obj) {
                    C2241861Ci5 data = (C2241861Ci5) obj;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(data, "data");
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C10754042j c10754042j = new C10754042j(context, null, 0);
                    DuxTextView duxTextView = c10754042j.a;
                    if (duxTextView != null) {
                        duxTextView.setText(data.LIZJ);
                    }
                    return c10754042j;
                }
            };
            this.d = r0;
            tagScrollGroup.setAdapter(r0);
            tagScrollGroup.LIZIZ(0, false);
            tagScrollGroup.setOnSelectListener(new InterfaceC2241581Chd() { // from class: X.1Chc
                @Override // X.InterfaceC2241581Chd
                public final void LIZ(Set<Integer> set) {
                    int iIntValue;
                    C2241491ChU c2241491ChU;
                    C2241861Ci5 c2241861Ci52;
                    if (((HashSet) set).size() <= 0) {
                        return;
                    }
                    Intrinsics.checkNotNull(set);
                    Integer num = (Integer) CollectionsKt___CollectionsKt.firstOrNull(set);
                    if (num != null && (iIntValue = num.intValue()) >= 0 && (c2241491ChU = this.LIZ.d) != null && (c2241861Ci52 = (C2241861Ci5) c2241491ChU.LIZ.get(iIntValue)) != null) {
                        int i2 = c2241861Ci52.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onSelected pos:");
                        sb.append(iIntValue);
                        sb.append(" oldGroup:");
                        sb.append(this.LIZ.c);
                        sb.append(" newGroup:");
                        sb.append(i2);
                        C1677660teL.LIZ("TagFilter", StringBuilderCache.release(sb));
                        NoticePageTagFilterPresenter noticePageTagFilterPresenter = this.LIZ;
                        if (noticePageTagFilterPresenter.c == i2) {
                            return;
                        }
                        NoticePageTagFilterVM noticePageTagFilterVMT = noticePageTagFilterPresenter.T();
                        int iLIZ = C2241431ChO.LIZ(nContext);
                        int i3 = this.LIZ.c;
                        C2241611Chg c2241611ChgFl1 = noticePageTagFilterVMT.fl1();
                        if (c2241611ChgFl1 != null) {
                            c2241611ChgFl1.fl1(iLIZ, i3, i2, true);
                        }
                        this.LIZ.c = i2;
                    }
                }
            });
        }
    }
}
