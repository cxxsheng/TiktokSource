package com.ss.android.ugc.aweme.choosemusic.bullet;

import X.C09BC;
import X.C0LYF;
import X.C1318760kJT;
import X.C1333470khC;
import X.C1333490khE;
import X.C1333500khF;
import X.C1333560khL;
import X.C1333620khR;
import X.C1344560kz5;
import X.InterfaceC1333550khK;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.choosemusic.MusicSearchStateViewModel;
import com.ss.android.ugc.aweme.choosemusic.bullet.MusicBulletDelegate;
import com.ss.android.ugc.aweme.choosemusic.bullet.event.SearchLynxCardShowEvent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MusicBulletDelegate extends DefaultBulletContainer implements Observer<C09BC> {

    /* renamed from: m, reason: collision with root package name */
    public final C1318760kJT f8888m;
    public final MusicSearchStateViewModel n;
    public boolean o;
    public C1333470khC p;
    public C1333560khL q;
    public String r;
    public JSONObject s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8889t;

    @Override // X.InterfaceC893040Ytv
    public final void LJIL(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.DefaultBulletContainer
    public final boolean LJJIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.DefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.DefaultBulletContainer
    public final JSONObject LJJIJIIJIL() throws JSONException {
        String str;
        String str2;
        String str3;
        Set<String> setKeySet;
        JSONObject jSONObject;
        Object obj;
        JSONObject jSONObject2 = new JSONObject();
        String str4 = this.r;
        Object obj2 = "";
        if (str4 == null) {
            str4 = "";
        }
        jSONObject2.put("createId", str4);
        C1333560khL c1333560khL = this.q;
        if (c1333560khL == null || (str = c1333560khL.LIZ) == null) {
            str = "";
        }
        jSONObject2.put("keyword", str);
        C1333470khC c1333470khC = this.p;
        if (c1333470khC == null || (str2 = c1333470khC.LIZ) == null) {
            str2 = "";
        }
        jSONObject2.put("searchId", str2);
        jSONObject2.put("preIndex", -1);
        jSONObject2.put("scrollIndex", -1);
        jSONObject2.put("rank", this.d);
        jSONObject2.put("reactId", this.c);
        jSONObject2.put("screenWidth", UIUtils.getScreenWidth(this.e));
        jSONObject2.put("currentUid", AccountProxyService.userService().getCurUserId());
        C1333470khC c1333470khC2 = this.p;
        if (c1333470khC2 == null || (str3 = c1333470khC2.LIZJ) == null) {
            str3 = "";
        }
        jSONObject2.put("impId", str3);
        C1333470khC c1333470khC3 = this.p;
        if (c1333470khC3 != null && (obj = c1333470khC3.LIZIZ) != null) {
            obj2 = obj;
        }
        String json = GsonUtil.toJson(obj2);
        json.toString();
        jSONObject2.put("logPb", json);
        JSONObject jSONObject3 = this.s;
        if (jSONObject3 != null) {
            jSONObject2.put("storage_data", jSONObject3);
        }
        C1333490khE c1333490khE = C1344560kz5.LJIJJLI;
        Integer num = this.d;
        c1333490khE.getClass();
        if (num != null && c1333490khE.LIZ.get(num.toString()) != null) {
            HashMap<String, JSONObject> map = c1333490khE.LIZ.get(num.toString());
            if (map != null) {
                setKeySet = map.keySet();
            } else {
                setKeySet = null;
            }
            Intrinsics.checkNotNull(setKeySet);
            for (String str5 : setKeySet) {
                Intrinsics.checkNotNullExpressionValue(str5, "next(...)");
                String str6 = str5;
                HashMap<String, JSONObject> map2 = c1333490khE.LIZ.get(num.toString());
                if (map2 != null) {
                    jSONObject = map2.get(str6);
                } else {
                    jSONObject = null;
                }
                jSONObject2.put(str6, GsonUtil.fromJson(String.valueOf(jSONObject), Map.class));
            }
        }
        return jSONObject2;
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.DefaultBulletContainer
    public final void LJJIJLIJ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1333620khR.LIZ(0, BgAudioManagerClient.API_CALLBACK_EXCEPTION, schema);
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.DefaultBulletContainer
    public final void LJJIL(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1333620khR.LIZ(0, "fail", uri);
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.DefaultBulletContainer
    public final void LJJIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1333620khR.LIZ(0, "start", schema);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null && Intrinsics.areEqual(c09bc.LIZ, "MUSIC_VISIBILITY")) {
            Object obj2 = c09bc.LIZIZ;
            if (obj2 == null) {
                obj2 = null;
            }
            Boolean bool = (Boolean) obj2;
            Intrinsics.checkNotNull(bool);
            this.o = bool.booleanValue();
            if (bool.booleanValue()) {
                LJJJI("viewAppear", new JSONObject());
            } else {
                LJJJI("viewDisappear", new JSONObject());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.DefaultBulletContainer
    public final void LJJIJL(DynamicPatch dynamicPatch) {
        String rawData;
        String schema = dynamicPatch.getSchema();
        int i = 0;
        if (schema != null && schema.length() != 0 && (rawData = dynamicPatch.getRawData()) != null && rawData.length() != 0) {
            Uri uri = Uri.parse(dynamicPatch.getSchema());
            String queryParameter = uri.getQueryParameter("channel");
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (queryParameter != null && queryParameter2 != null) {
                if (!GeckoUtils.checkIsExists(queryParameter)) {
                    i = 1;
                }
            } else {
                i = 2;
            }
        } else {
            i = 3;
        }
        String schema2 = dynamicPatch.getSchema();
        SearchLynxCardShowEvent searchLynxCardShowEvent = new SearchLynxCardShowEvent();
        searchLynxCardShowEvent.LJIJJ = Integer.valueOf(i);
        Intrinsics.checkNotNull(searchLynxCardShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.choosemusic.bullet.event.BaseCardShowEvent");
        searchLynxCardShowEvent.LJIJJLI = schema2;
        Intrinsics.checkNotNull(searchLynxCardShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.choosemusic.bullet.event.BaseCardShowEvent");
        searchLynxCardShowEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.DefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) throws JSONException {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        if (this.e != null) {
            C1318760kJT c1318760kJT = this.f8888m;
            if (c1318760kJT != null) {
                c1318760kJT.al1("MUSIC_VISIBILITY", this, false);
            }
            ((C1333500khF) this.f8889t.getValue()).a = new InterfaceC1333550khK() { // from class: X.0khD
                @Override // X.InterfaceC1333550khK
                public final void LIZ(boolean z) {
                    if (z) {
                        MusicBulletDelegate musicBulletDelegate = this.LIZ;
                        if (musicBulletDelegate.o) {
                            musicBulletDelegate.LJJJI("viewAppear", new JSONObject());
                            return;
                        }
                        return;
                    }
                    this.LIZ.LJJJI("viewDisappear", new JSONObject());
                }
            };
            MusicSearchStateViewModel musicSearchStateViewModel = this.n;
            if (musicSearchStateViewModel != null && (liveData = (LiveData) musicSearchStateViewModel.a.getValue()) != null) {
                liveData.observe(this.e, (C1333500khF) this.f8889t.getValue());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.DefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) throws JSONException {
        Integer num;
        LiveData liveData;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        C1318760kJT c1318760kJT = this.f8888m;
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this);
        }
        MusicSearchStateViewModel musicSearchStateViewModel = this.n;
        if (musicSearchStateViewModel != null && (liveData = (LiveData) musicSearchStateViewModel.a.getValue()) != null) {
            liveData.removeObserver((C1333500khF) this.f8889t.getValue());
        }
        MusicSearchStateViewModel musicSearchStateViewModel2 = this.n;
        if (musicSearchStateViewModel2 != null && (num = (Integer) ((LiveData) musicSearchStateViewModel2.a.getValue()).getValue()) != null && num.intValue() == 0) {
            return;
        }
        LJJJI("viewDisappear", new JSONObject());
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.DefaultBulletContainer
    public final void LJJJ(int i, String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1333620khR.LIZ(i, "success", uri);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicBulletDelegate(RecyclerView recyclerView, C0LYF itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f8889t = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(93));
        FragmentActivity fragmentActivity = this.e;
        Intrinsics.checkNotNull(fragmentActivity);
        this.n = (MusicSearchStateViewModel) ViewModelProviders.of(fragmentActivity).get(MusicSearchStateViewModel.class);
        FragmentActivity fragmentActivity2 = this.e;
        Intrinsics.checkNotNull(fragmentActivity2);
        this.f8888m = (C1318760kJT) ViewModelProviders.of(fragmentActivity2).get(C1318760kJT.class);
    }
}
