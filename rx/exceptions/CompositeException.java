package rx.exceptions;

import X.AbstractC1281600jLX;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes21.dex */
public final class CompositeException extends RuntimeException {
    public static final long serialVersionUID = 3026362227162912146L;
    public Throwable cause;
    public final List<Throwable> exceptions;
    public final String message;

    public static final class CompositeExceptionCausalChain extends RuntimeException {
        public static final long serialVersionUID = 3875212506787802066L;

        @Override // java.lang.Throwable
        public String getMessage() {
            return "Chain of Causes for CompositeException In Order Received =>";
        }
    }

    public List<Throwable> getExceptions() {
        return this.exceptions;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        if (this.cause == null) {
            CompositeExceptionCausalChain compositeExceptionCausalChain = new CompositeExceptionCausalChain();
            HashSet hashSet = new HashSet();
            Iterator<Throwable> it = this.exceptions.iterator();
            CompositeExceptionCausalChain compositeExceptionCausalChain2 = compositeExceptionCausalChain;
            while (it.hasNext()) {
                Throwable next = it.next();
                if (!hashSet.contains(next)) {
                    hashSet.add(next);
                    ArrayList arrayList = new ArrayList();
                    Throwable cause = next.getCause();
                    if (cause != null && cause != next) {
                        while (true) {
                            arrayList.add(cause);
                            Throwable cause2 = cause.getCause();
                            if (cause2 == null || cause2 == cause) {
                                break;
                            }
                            cause = cause.getCause();
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Throwable th = (Throwable) it2.next();
                        if (hashSet.contains(th)) {
                            next = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                        } else {
                            hashSet.add(th);
                        }
                    }
                    try {
                        compositeExceptionCausalChain2.initCause(next);
                    } catch (Throwable unused) {
                    }
                    Throwable cause3 = compositeExceptionCausalChain2.getCause();
                    if (cause3 != null && cause3 != compositeExceptionCausalChain2) {
                        while (true) {
                            Throwable cause4 = cause3.getCause();
                            if (cause4 == null || cause4 == cause3) {
                                break;
                            }
                            cause3 = cause3.getCause();
                        }
                        compositeExceptionCausalChain2 = cause3;
                    }
                }
            }
            this.cause = compositeExceptionCausalChain;
        }
        return this.cause;
    }

    public CompositeException(Collection<? extends Throwable> collection) {
        this(null, collection);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(final PrintStream printStream) {
        LIZIZ(new AbstractC1281600jLX(printStream) { // from class: X.0jLV
            public final PrintStream LIZ;

            @Override // X.AbstractC1281600jLX
            public final Object LIZ() {
                return this.LIZ;
            }

            {
                this.LIZ = printStream;
            }

            @Override // X.AbstractC1281600jLX
            public final void LIZIZ(Object obj) {
                this.LIZ.println(obj);
            }
        });
    }

    @Override // java.lang.Throwable
    public void printStackTrace(final PrintWriter printWriter) {
        LIZIZ(new AbstractC1281600jLX(printWriter) { // from class: X.0jLW
            public final PrintWriter LIZ;

            @Override // X.AbstractC1281600jLX
            public final Object LIZ() {
                return this.LIZ;
            }

            {
                this.LIZ = printWriter;
            }

            @Override // X.AbstractC1281600jLX
            public final void LIZIZ(Object obj) {
                this.LIZ.println(obj);
            }
        });
    }

    public CompositeException(Throwable... thArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (thArr != null) {
            for (Throwable th : thArr) {
                if (th instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th).getExceptions());
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException());
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException());
        }
        arrayList.addAll(linkedHashSet);
        List<Throwable> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.exceptions = listUnmodifiableList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(listUnmodifiableList.size());
        sb.append(" exceptions occurred. ");
        this.message = StringBuilderCache.release(sb);
    }

    public final void LIZIZ(AbstractC1281600jLX abstractC1281600jLX) {
        StringBuilder sb = new StringBuilder(128);
        sb.append(this);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb.append("\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        int i = 1;
        for (Throwable th : this.exceptions) {
            sb.append("  ComposedException ");
            sb.append(i);
            sb.append(" :\n");
            LIZ(sb, th, "\t");
            i++;
        }
        synchronized (abstractC1281600jLX.LIZ()) {
            abstractC1281600jLX.LIZIZ(sb.toString());
        }
    }

    public CompositeException(String str, Collection<? extends Throwable> collection) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            for (Throwable th : collection) {
                if (th instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th).getExceptions());
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException());
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException());
        }
        arrayList.addAll(linkedHashSet);
        List<Throwable> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.exceptions = listUnmodifiableList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(listUnmodifiableList.size());
        sb.append(" exceptions occurred. ");
        this.message = StringBuilderCache.release(sb);
    }

    public static void LIZ(StringBuilder sb, Throwable th, String str) {
        sb.append(str);
        sb.append(th);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append("\t\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        if (th.getCause() != null) {
            sb.append("\tCaused by: ");
            LIZ(sb, th.getCause(), "");
        }
    }
}
