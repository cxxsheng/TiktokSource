package com.ss.android.ugc.aweme.im.service.model;

import X.C083M;
import X.C1839950xs6;
import X.C1840060xsH;
import X.C1840150xsQ;
import X.C1843550xxu;
import android.view.View;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes31.dex */
public final class ListParams {
    public IMContactSelectDataConfig LIZ;
    public ICellInterceptorPanelEventListener LIZIZ;
    public ChooseMode LIZJ;
    public List<String> LIZLLL;
    public List<String> LJ;
    public List<IMContact> LJFF;
    public List<String> LJI;
    public int LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;
    public List<AvatarAttachedType> LJIIJ;
    public ShowType LJIIJJI;
    public C1843550xxu LJIIL;
    public C083M LJIILIIL;
    public String LJIILJJIL;
    public Function1<? super List<? extends IMContact>, Unit> LJIILL;
    public Function2<? super IMContact, ? super String, String> LJIILLIIL;
    public boolean LJIIZILJ;
    public View LJIJ;
    public boolean LJIJI;
    public C1839950xs6 LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;
    public boolean LJJIIJ;
    public Integer LJJIIJZLJL;
    public boolean LJJIIZ;
    public SharedFlow<String> LJJIIZI;
    public boolean LJJIJ;
    public C1840060xsH LJJIJIIJI;
    public Integer LJJIJIIJIL;
    public C1840150xsQ LJJIJIL;
    public String LJJIJL;

    public /* synthetic */ ListParams(int i) {
        this();
    }

    public ListParams() {
        this.LIZJ = new ChooseMode.Button("分享");
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        new ArrayList();
        this.LJIIJ = new ArrayList();
        this.LJJIIZ = true;
    }

    public static final class Builder {
        public IMContactSelectDataConfig LIZ;
        public ICellInterceptorPanelEventListener LIZIZ;
        public int LJII;
        public String LJIIIIZZ;
        public int LJIIIZ;
        public C1843550xxu LJIIL;
        public C083M LJIILIIL;
        public String LJIILJJIL;
        public Function2<? super IMContact, ? super String, String> LJIILL;
        public Function1<? super List<? extends IMContact>, Unit> LJIILLIIL;
        public boolean LJIIZILJ;
        public View LJIJ;
        public boolean LJIJI;
        public C1839950xs6 LJIJJ;
        public boolean LJIJJLI;
        public boolean LJIL;
        public boolean LJJ;
        public boolean LJJI;
        public boolean LJJIFFI;
        public boolean LJJII;
        public boolean LJJIII;
        public Integer LJJIIJ;
        public SharedFlow<String> LJJIIZ;
        public boolean LJJIIZI;
        public C1840060xsH LJJIJ;
        public Integer LJJIJIIJI;
        public String LJJIJIIJIL;
        public C1840150xsQ LJJIJIL;
        public ChooseMode LIZJ = new ChooseMode.Button("分享");
        public final List<String> LIZLLL = new ArrayList();
        public List<String> LJ = new ArrayList();
        public List<IMContact> LJFF = new ArrayList();
        public List<String> LJI = new ArrayList();
        public List<AvatarAttachedType> LJIIJ = new ArrayList();
        public ShowType LJIIJJI = ShowType.HIGH;
        public boolean LJJIIJZLJL = true;

        public final ListParams build() {
            ListParams listParams = new ListParams(0);
            listParams.LIZ = this.LIZ;
            listParams.LIZIZ = this.LIZIZ;
            listParams.LIZJ = this.LIZJ;
            listParams.LIZLLL = this.LIZLLL;
            listParams.LJ = this.LJ;
            listParams.LJFF = this.LJFF;
            listParams.LJII = this.LJII;
            listParams.LJI = this.LJI;
            listParams.LJIIIIZZ = this.LJIIIIZZ;
            listParams.LJIIIZ = this.LJIIIZ;
            listParams.LJIIJ = this.LJIIJ;
            listParams.LJIIJJI = this.LJIIJJI;
            listParams.LJIIL = this.LJIIL;
            listParams.LJIILIIL = this.LJIILIIL;
            listParams.LJIILJJIL = this.LJIILJJIL;
            listParams.LJIILL = this.LJIILLIIL;
            listParams.LJIILLIIL = this.LJIILL;
            listParams.LJIIZILJ = this.LJIIZILJ;
            listParams.LJIJ = this.LJIJ;
            listParams.LJIJI = this.LJIJI;
            listParams.LJIJJ = this.LJIJJ;
            listParams.LJIJJLI = this.LJIJJLI;
            listParams.LJJ = this.LJIL;
            listParams.LJJI = this.LJJ;
            listParams.LJJII = this.LJJIFFI;
            listParams.LJJIFFI = this.LJJI;
            listParams.LJJIII = this.LJJII;
            listParams.LJJIIJ = this.LJJIII;
            listParams.LJJIIJZLJL = this.LJJIIJ;
            listParams.LJJIIZ = this.LJJIIJZLJL;
            listParams.LJJIIZI = this.LJJIIZ;
            listParams.LJJIJ = this.LJJIIZI;
            listParams.LJJIJIIJI = this.LJJIJ;
            listParams.LJJIJIIJIL = this.LJJIJIIJI;
            listParams.LJJIJL = this.LJJIJIIJIL;
            listParams.LJJIJIL = this.LJJIJIL;
            return listParams;
        }

        public final Builder contactListConfig(IMContactSelectDataConfig iMContactSelectDataConfig) {
            this.LIZ = iMContactSelectDataConfig;
            return this;
        }

        public final Builder showGroupMemberCount(boolean z) {
            this.LJIJJLI = z;
            return this;
        }

        public final Builder avatarAttachedType(List<AvatarAttachedType> avatarAttachedType) {
            Intrinsics.checkNotNullParameter(avatarAttachedType, "avatarAttachedType");
            this.LJIIJ = avatarAttachedType;
            return this;
        }

        public final Builder cellInterceptor(ICellInterceptorPanelEventListener cellInterceptor) {
            Intrinsics.checkNotNullParameter(cellInterceptor, "cellInterceptor");
            this.LIZIZ = cellInterceptor;
            return this;
        }

        public final Builder chatIconLocation(String chatIconLocation) {
            Intrinsics.checkNotNullParameter(chatIconLocation, "chatIconLocation");
            this.LJIILJJIL = chatIconLocation;
            return this;
        }

        public final Builder chooseMode(ChooseMode chooseMode) {
            Intrinsics.checkNotNullParameter(chooseMode, "chooseMode");
            this.LIZJ = chooseMode;
            return this;
        }

        public final Builder showType(ShowType showType) {
            Intrinsics.checkNotNullParameter(showType, "showType");
            this.LJIIJJI = showType;
            return this;
        }
    }
}
