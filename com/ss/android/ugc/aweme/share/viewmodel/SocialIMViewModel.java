package com.ss.android.ugc.aweme.share.viewmodel;

import X.AbstractC1069140dor;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SocialIMViewModel extends ViewModel {
    public static final /* synthetic */ int p = 0;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<List<IMContact>> d;
    public final MutableLiveData<List<IMContact>> e;
    public final Lazy f;
    public final LinkedHashSet<AbstractC1069140dor> g;
    public final MutableLiveData<IMContact> h;
    public final MutableLiveData<List<IMContact>> i;
    public final MutableLiveData<List<IMContact>> j;
    public List<ShareChannelModel> k;
    public final Set<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f12338m;
    public final MutableLiveData<Boolean> n;
    public final List<Integer> o;

    public final void Zk1() {
        List<IMContact> value = this.e.getValue();
        if (value != null) {
            value.clear();
        }
        MutableLiveData<List<IMContact>> mutableLiveData = this.e;
        mutableLiveData.postValue(mutableLiveData.getValue());
    }

    public SocialIMViewModel() {
        new MutableLiveData();
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>(new ArrayList());
        this.e = new MutableLiveData<>(new ArrayList());
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(900));
        this.g = new LinkedHashSet<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>(new ArrayList());
        new ArrayList();
        this.j = new MutableLiveData<>(new ArrayList());
        new ArrayList();
        new ArrayList();
        new LinkedHashSet();
        this.l = new LinkedHashSet();
        new ArrayList();
        Boolean bool = Boolean.FALSE;
        this.f12338m = new MutableLiveData<>(bool);
        this.n = new MutableLiveData<>(bool);
        this.o = new ArrayList();
    }

    public final void al1(IMContact contact) {
        int size;
        Intrinsics.checkNotNullParameter(contact, "contact");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove contact ");
        sb.append(contact);
        sb.append(" contacts size ");
        List<IMContact> value = this.e.getValue();
        int size2 = 0;
        if (value != null) {
            size = value.size();
        } else {
            size = 0;
        }
        sb.append(size);
        CrashlyticsWrapper.log("SocialViewModel", StringBuilderCache.release(sb));
        List<IMContact> value2 = this.e.getValue();
        if (value2 != null) {
            value2.remove(contact);
        }
        MutableLiveData<List<IMContact>> mutableLiveData = this.e;
        mutableLiveData.postValue(mutableLiveData.getValue());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" contacts size ");
        List<IMContact> value3 = this.e.getValue();
        if (value3 != null) {
            size2 = value3.size();
        }
        sb2.append(size2);
        CrashlyticsWrapper.log("SocialViewModel", StringBuilderCache.release(sb2));
    }

    public final void Yk1(IMContact contact, int i) {
        int size;
        Intrinsics.checkNotNullParameter(contact, "contact");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add contact ");
        sb.append(contact);
        sb.append(" contacts size ");
        List<IMContact> value = this.e.getValue();
        int size2 = 0;
        if (value != null) {
            size = value.size();
        } else {
            size = 0;
        }
        sb.append(size);
        sb.append(" pos ");
        sb.append(i);
        CrashlyticsWrapper.log("SocialViewModel", StringBuilderCache.release(sb));
        contact.putExtra("rank", Integer.valueOf(i));
        List<IMContact> value2 = this.e.getValue();
        if (value2 == null || !value2.contains(contact)) {
            List<IMContact> value3 = this.e.getValue();
            if (value3 != null) {
                value3.add(contact);
            }
            MutableLiveData<List<IMContact>> mutableLiveData = this.e;
            mutableLiveData.postValue(mutableLiveData.getValue());
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" contacts size ");
        List<IMContact> value4 = this.e.getValue();
        if (value4 != null) {
            size2 = value4.size();
        }
        sb2.append(size2);
        CrashlyticsWrapper.log("SocialViewModel", StringBuilderCache.release(sb2));
    }
}
