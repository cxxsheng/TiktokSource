package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C262620AAv;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ShowExperienceInfo implements InterfaceC2508409lX {
    public static final C262620AAv Companion = new C262620AAv();
    public static final InterfaceC21248117ym<ShowExperienceInfo> META;
    public static final InterfaceC21252217zR meta_player_progress_bar_skin;
    public static final InterfaceC21252217zR meta_vs_comment_style;
    public static final InterfaceC21252217zR meta_vs_comment_switcher;
    public static final InterfaceC21252217zR meta_xigua_tv_cast_config;
    public transient FlexDataNode dataNode;

    @SerializedName("player_progress_bar_skin")
    public PlayerProgressBarSkin playerProgressBarSkin;

    @SerializedName("vs_comment_style")
    public int vsCommentStyle;

    @SerializedName("vs_comment_switcher")
    public boolean vsCommentSwitcher;

    @SerializedName("xigua_tv_cast_config")
    public int xiGuaTvCastConfig;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShowExperienceInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ShowExperienceInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("player_progress_bar_skin", 1, new C21247617yh("webcast.data.PlayerProgressBarSkin"), AFLambdaS301S0000000_5.get$arr$(2964));
        meta_player_progress_bar_skin = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("vs_comment_style", 101, C260330A2a.LIZJ, null);
        meta_vs_comment_style = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("vs_comment_switcher", 102, C260360A2d.LIZJ, null);
        meta_vs_comment_switcher = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("xigua_tv_cast_config", 2, C0A2Z.LIZJ, null);
        meta_xigua_tv_cast_config = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShowExperienceInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShowExperienceInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ShowExperienceInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
