package com.ss.android.ugc.aweme.dsp.playlist.videopublishment;

import X.C0L4C;
import X.C2188161Adf;
import X.C2188171Adg;
import X.C2191871Aje;
import X.C509000Jqx;
import X.C510070Jsg;
import Y.ACListenerS10S1200000_24;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.commerce.Anchor;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlaylistVideoEntranceFragment extends Fragment implements SceneInterface {
    public TextView c;
    public TextView d;
    public PageContext e;
    public PlaylistVideoLogParams f;
    public boolean g = true;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 454));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playlist/videopublishment/PlaylistVideoEntranceFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PlaylistVideoEntranceFragment";
    }

    public final C2188171Adg vV() {
        return (C2188171Adg) this.h.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        PageContext pageContext;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        PlaylistVideoLogParams playlistVideoLogParams = null;
        if (arguments != null) {
            pageContext = (PageContext) arguments.getParcelable("page_context");
        } else {
            pageContext = null;
        }
        this.e = pageContext;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            playlistVideoLogParams = (PlaylistVideoLogParams) arguments2.getParcelable("log_params");
        }
        this.f = playlistVideoLogParams;
    }

    public final Anchor uV(String str, String str2) {
        String string;
        String str3;
        Integer num;
        Anchor anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
        anchor.setId(str);
        anchor.setTitle(str2);
        anchor.setTag(C2191871Aje.LIZIZ());
        anchor.setType(AnchorBusinessType.MUSIC_PLAYLIST.getTYPE());
        anchor.setSource(1);
        anchor.setFrom("outer_add");
        if (StringUtilsKt.isNonNullOrEmpty(C0L4C.LIZ().getAnchorUrl())) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(C0L4C.LIZ().getAnchorUrl()));
            anchor.setIcon(urlModel);
        }
        HashMap map = new HashMap();
        PlaylistVideoLogParams playlistVideoLogParams = this.f;
        if (playlistVideoLogParams == null || (num = playlistVideoLogParams.f) == null || (string = num.toString()) == null) {
            string = ProfileManager.VERSION;
        }
        map.put("is_from_shoot_guide", string);
        PlaylistVideoLogParams playlistVideoLogParams2 = this.f;
        if (playlistVideoLogParams2 == null || (str3 = playlistVideoLogParams2.d) == null) {
            str3 = "";
        }
        map.put("shoot_previous_page", str3);
        anchor.setPublishParams(map);
        return anchor;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xw_res_0x7f0abbcd);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xx_res_0x7f0abbce);
        Bundle arguments = getArguments();
        Boolean boolValueOf = null;
        if (arguments != null) {
            string = arguments.getString("disable_toast");
        } else {
            string = null;
        }
        TextView textView = this.c;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS10S1200000_24(textView, this, string, 0));
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS10S1200000_24(textView2, this, string, 1));
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("playlist_id")) != null) {
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                string3 = arguments3.getString("playlist_title");
            } else {
                string3 = null;
            }
            Bundle arguments4 = getArguments();
            if (arguments4 != null) {
                string4 = arguments4.getString("cover_url");
            } else {
                string4 = null;
            }
            C2188171Adg c2188171AdgVV = vV();
            if (string3 == null) {
                string3 = "";
            }
            if (string4 == null) {
                string4 = "";
            }
            c2188171AdgVV.c = new C2188161Adf(string2, string3, string4);
        }
        MutableLiveData mutableLiveData = vV().e;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C510070Jsg.LIZ(viewLifecycleOwner, mutableLiveData, new ALambdaS908S0100000_24(this, 377));
        vV().g.observe(getViewLifecycleOwner(), new C509000Jqx(new ALambdaS930S0100000_46(this, 357)));
        vV().k.observe(getViewLifecycleOwner(), new C509000Jqx(new ALambdaS930S0100000_46(this, 358)));
        vV().i.observe(getViewLifecycleOwner(), new C509000Jqx(new ALambdaS930S0100000_46(this, 359)));
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            boolValueOf = Boolean.valueOf(arguments5.getBoolean("button_enable", true));
        }
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            vV().d.postValue(bool);
        } else {
            vV().d.postValue(Boolean.TRUE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2415, viewGroup, false);
    }
}
