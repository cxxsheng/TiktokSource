package com.vivo.push.g;

import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public final class ah {
    public static aa b(com.vivo.push.v vVar) {
        int iB = vVar.b();
        if (iB != 20) {
            if (iB != 2016) {
                switch (iB) {
                    case 1:
                        return new ab(vVar);
                    case 2:
                        return new l(vVar);
                    case 3:
                        return new t(vVar);
                    case 4:
                        return new u(vVar);
                    case 5:
                        return new x(vVar);
                    case 6:
                        return new y(vVar);
                    case 7:
                        return new r(vVar);
                    case 8:
                        return new p(vVar);
                    case 9:
                        return new k(vVar);
                    case 10:
                        return new h(vVar);
                    case 11:
                        return new ae(vVar);
                    default:
                        return null;
                }
            }
            return new o(vVar);
        }
        return new ag(vVar);
    }

    public static com.vivo.push.s a(com.vivo.push.v vVar) {
        int iB = vVar.b();
        if (iB != 20) {
            if (iB != 100) {
                if (iB != 101) {
                    switch (iB) {
                        case 0:
                            break;
                        case 1:
                            return new ab(vVar);
                        case 2:
                            return new l(vVar);
                        case 3:
                            return new t(vVar);
                        case 4:
                            return new u(vVar);
                        case 5:
                            return new x(vVar);
                        case 6:
                            return new y(vVar);
                        case 7:
                            return new r(vVar);
                        case 8:
                            return new p(vVar);
                        case 9:
                            return new k(vVar);
                        case 10:
                            return new h(vVar);
                        case 11:
                            return new ae(vVar);
                        case 12:
                            return new j(vVar);
                        default:
                            switch (iB) {
                                case Constants.ASSEMBLE_PUSH_RETRY_INTERVAL /* 2000 */:
                                case 2001:
                                case 2002:
                                case 2003:
                                case 2004:
                                case 2005:
                                case 2008:
                                case 2009:
                                case 2010:
                                case 2011:
                                case 2012:
                                case 2013:
                                case 2014:
                                case 2015:
                                    break;
                                case 2006:
                                    return new a(vVar);
                                case 2007:
                                    return new aj(vVar);
                                default:
                                    return null;
                            }
                    }
                    return new ai(vVar);
                }
                return new c(vVar);
            }
            return new b(vVar);
        }
        return new ag(vVar);
    }
}
