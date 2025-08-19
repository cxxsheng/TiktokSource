package org.eclipse.mat.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class SimpleStringTokenizer implements Iterable<String> {
    public char delim;
    public String subject;

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return new Iterator<String>() { // from class: org.eclipse.mat.util.SimpleStringTokenizer.1
            public int maxPosition;
            public int position;

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.position < this.maxPosition) {
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public String next() {
                int i = this.position;
                if (i < this.maxPosition) {
                    SimpleStringTokenizer simpleStringTokenizer = SimpleStringTokenizer.this;
                    int iIndexOf = simpleStringTokenizer.subject.indexOf(simpleStringTokenizer.delim, i);
                    if (iIndexOf < 0) {
                        String strSubstring = SimpleStringTokenizer.this.subject.substring(this.position);
                        this.position = this.maxPosition;
                        return strSubstring;
                    }
                    String strSubstring2 = SimpleStringTokenizer.this.subject.substring(this.position, iIndexOf);
                    this.position = iIndexOf + 1;
                    return strSubstring2;
                }
                throw new NoSuchElementException();
            }

            {
                this.maxPosition = SimpleStringTokenizer.this.subject.length();
            }
        };
    }

    public SimpleStringTokenizer(String str, char c) {
        this.subject = str;
        this.delim = c;
    }

    public static String[] split(String str, char c) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = new SimpleStringTokenizer(str, c).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().trim());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
