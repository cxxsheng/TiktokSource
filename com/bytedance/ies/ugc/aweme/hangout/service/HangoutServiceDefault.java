package com.bytedance.ies.ugc.aweme.hangout.service;

import X.C1351490lAG;
import X.C1BKT;
import X.C1BSK;
import X.C1DYZ;
import X.C20293614Lz;
import X.C2045607t5;
import X.InterfaceC1667310tNe;
import X.InterfaceC2180751AGg;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lego.Lego;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class HangoutServiceDefault implements IHangoutService {
    public final String LIZ = "";
    public final C2045607t5 LIZIZ = new C1BKT() { // from class: X.07t5
        @Override // X.C1BKT
        public final void LIZ(Activity activity) {
        }

        @Override // X.C1BKT
        public final boolean LIZJ(String str) {
            return false;
        }

        @Override // X.C1BKT
        public final void LJI() {
        }

        @Override // X.C1BKT
        public final void LJIIIIZZ(Integer num, String str) {
        }

        @Override // X.C1BKT
        public final boolean LJIIJJI() {
            return false;
        }

        @Override // X.C1BKT
        public final C11IY LJIIJ() {
            return new C11IY() { // from class: X.07t4
                @Override // X.C11IY
                public final void LIZ(Map<String, ? extends Object> map, Function1<? super Boolean, Unit> function1) {
                }

                @Override // X.C11IY
                public final void LIZIZ(Map<String, ? extends Object> map) {
                }

                @Override // X.C11IY
                public final void LIZJ(Object listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // X.C11IY
                public final void LIZLLL(String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                }

                @Override // X.C11IY
                public final void LJ(Object listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }
            };
        }

        @Override // X.C1BKT
        public final void LJIIIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        @Override // X.C1BKT
        public final boolean LIZLLL(String enterFrom, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            return false;
        }
    };

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJII(Fragment fragment) {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Object LJIIIIZZ() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final String LJIIJ(String hangoutOpen, String knowLedgeOpen, String str, String str2) {
        Intrinsics.checkNotNullParameter(hangoutOpen, "hangoutOpen");
        Intrinsics.checkNotNullParameter(knowLedgeOpen, "knowLedgeOpen");
        return "";
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJIIJJI() {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIIL(Lego.Transaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final String LJIILIIL() {
        return "经验";
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIILJJIL(C20293614Lz param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJIILLIIL(Object args, String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(args, "args");
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJIIZILJ(Aweme aweme) {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final AbsGlobalNitaView LJIJ() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final SmartRoute LJIJI(SmartRoute route, C1351490lAG searchContext) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(searchContext, "searchContext");
        return route;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIJJ(EventMapBuilder eventMapBuilder, boolean z) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIJJLI() {
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJJ(String toTabId, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(toTabId, "toTabId");
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Intent LJJIFFI(Context context, Uri uri, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJJII(FeedParam feedParam) {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJJIII(FeedParam feedParam) {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final InterfaceC1667310tNe LJJIIJ() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void init() {
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final C1BKT LJJI() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final String getEventType() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final C1DYZ LIZ() {
        return new C1DYZ() { // from class: X.1BFG
            @Override // X.C1DYZ
            public final Drawable LIZ() {
                return null;
            }

            @Override // X.C1DYZ
            public final Drawable LIZIZ() {
                return null;
            }

            @Override // X.C1DYZ
            public final Drawable LIZJ() {
                return null;
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Map<String, String> LJIIIZ() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Fragment LJIILL() {
        return new Fragment();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final C1BSK LJJIIJZLJL() {
        return new C1BSK() { // from class: X.14M4
            @Override // X.C1BSK
            public final boolean LIZ(C20293314Lw params, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(params, "params");
                return false;
            }

            @Override // X.C1BSK
            public final void LIZIZ(FragmentActivity fragmentActivity, Bundle source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            {
                new C20293314Lw();
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final InterfaceC2180751AGg getFeedService() {
        return new InterfaceC2180751AGg() { // from class: X.1AGj
            @Override // X.InterfaceC2180751AGg
            public final C14N3 LIZ(View itemView, C1AIX vhContext) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
                return null;
            }

            @Override // X.InterfaceC2180751AGg
            public final C14N3 LIZLLL(View itemView, C1AIX vhContext) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
                return null;
            }

            @Override // X.InterfaceC2180751AGg
            public final InterfaceC2180701AGb LIZIZ(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return new InterfaceC2180701AGb() { // from class: X.14N5
                    @Override // X.InterfaceC2180701AGb
                    public final void BE(C2180711AGc operator) {
                        Intrinsics.checkNotNullParameter(operator, "operator");
                    }

                    @Override // X.InterfaceC2180701AGb
                    public final void Og0(C2180931AGy operator) {
                        Intrinsics.checkNotNullParameter(operator, "operator");
                    }

                    @Override // X.InterfaceC2180701AGb
                    public final InterfaceC20295814Mv om() {
                        return null;
                    }
                };
            }

            @Override // X.InterfaceC2180751AGg
            public final <Response, ReqParam> C1AGZ<Response, ReqParam> LIZJ(C1AGH<Response, ReqParam> config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return new C1AGZ<Response, ReqParam>() { // from class: X.1AGi
                    @Override // X.C1AGZ
                    public final C1AFW<Aweme, Response, ReqParam> LLLLLLZZ() {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
                    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
                        Intrinsics.checkNotNullParameter(view, "view");
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
                    public final boolean hasBind() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
                    public final void unbind() {
                    }
                };
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Map<String, String> LJIL(String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return MapsKt__MapsKt.emptyMap();
    }
}
